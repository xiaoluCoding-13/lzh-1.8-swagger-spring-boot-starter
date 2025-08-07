package com.lzh.swagger.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * @author zhehen.lu
 * @date 2024/7/3 14:54
 */
@ConfigurationProperties(
        prefix = "lzh.swagger"
)
public class SwaggerProperties {
    private Boolean enabled = true;
    private String host;
    private Map<String, DocketInfo> docket = new LinkedHashMap();

    public SwaggerProperties() {
    }

    public Boolean getEnabled() {
        return this.enabled;
    }

    public String getHost() {
        return this.host;
    }

    public Map<String, SwaggerProperties.DocketInfo> getDocket() {
        return this.docket;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public void setDocket(Map<String, SwaggerProperties.DocketInfo> docket) {
        this.docket = docket;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        } else if (!(o instanceof SwaggerProperties)) {
            return false;
        } else {
            SwaggerProperties other = (SwaggerProperties)o;
            if (!other.canEqual(this)) {
                return false;
            } else {
                label47: {
                    Object this$enabled = this.getEnabled();
                    Object other$enabled = other.getEnabled();
                    if (this$enabled == null) {
                        if (other$enabled == null) {
                            break label47;
                        }
                    } else if (this$enabled.equals(other$enabled)) {
                        break label47;
                    }

                    return false;
                }

                Object this$host = this.getHost();
                Object other$host = other.getHost();
                if (this$host == null) {
                    if (other$host != null) {
                        return false;
                    }
                } else if (!this$host.equals(other$host)) {
                    return false;
                }

                Object this$docket = this.getDocket();
                Object other$docket = other.getDocket();
                if (this$docket == null) {
                    if (other$docket != null) {
                        return false;
                    }
                } else if (!this$docket.equals(other$docket)) {
                    return false;
                }

                return true;
            }
        }
    }

    protected boolean canEqual(Object other) {
        return other instanceof SwaggerProperties;
    }

    @Override
    public int hashCode() {
        int result = 1;
        Object $enabled = this.getEnabled();
        result = result * 59 + ($enabled == null ? 43 : $enabled.hashCode());
        Object $host = this.getHost();
        result = result * 59 + ($host == null ? 43 : $host.hashCode());
        Object $docket = this.getDocket();
        result = result * 59 + ($docket == null ? 43 : $docket.hashCode());
        return result;
    }

    @Override
    public String toString() {
        return "SwaggerProperties(enabled=" + this.getEnabled() + ", host=" + this.getHost() + ", docket=" + this.getDocket() + ")";
    }

    public static class Contact {
        private String name = "";
        private String url = "";
        private String email = "";

        public Contact() {
        }

        public String getName() {
            return this.name;
        }

        public String getUrl() {
            return this.url;
        }

        public String getEmail() {
            return this.email;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        @Override
        public boolean equals(Object o) {
            if (o == this) {
                return true;
            } else if (!(o instanceof SwaggerProperties.Contact)) {
                return false;
            } else {
                SwaggerProperties.Contact other = (SwaggerProperties.Contact)o;
                if (!other.canEqual(this)) {
                    return false;
                } else {
                    label47: {
                        Object this$name = this.getName();
                        Object other$name = other.getName();
                        if (this$name == null) {
                            if (other$name == null) {
                                break label47;
                            }
                        } else if (this$name.equals(other$name)) {
                            break label47;
                        }

                        return false;
                    }

                    Object this$url = this.getUrl();
                    Object other$url = other.getUrl();
                    if (this$url == null) {
                        if (other$url != null) {
                            return false;
                        }
                    } else if (!this$url.equals(other$url)) {
                        return false;
                    }

                    Object this$email = this.getEmail();
                    Object other$email = other.getEmail();
                    if (this$email == null) {
                        if (other$email != null) {
                            return false;
                        }
                    } else if (!this$email.equals(other$email)) {
                        return false;
                    }

                    return true;
                }
            }
        }

        protected boolean canEqual(Object other) {
            return other instanceof SwaggerProperties.Contact;
        }

        @Override
        public int hashCode() {
            int result = 1;
            Object $name = this.getName();
            result = result * 59 + ($name == null ? 43 : $name.hashCode());
            Object $url = this.getUrl();
            result = result * 59 + ($url == null ? 43 : $url.hashCode());
            Object $email = this.getEmail();
            result = result * 59 + ($email == null ? 43 : $email.hashCode());
            return result;
        }

        @Override
        public String toString() {
            return "SwaggerProperties.Contact(name=" + this.getName() + ", url=" + this.getUrl() + ", email=" + this.getEmail() + ")";
        }
    }

    public static class GlobalOperationParameter {
        private String name = "";
        private String desc = "";
        private String modelRef = "";
        private String parameterType = "";
        private Boolean require;

        public GlobalOperationParameter() {
        }

        public String getName() {
            return this.name;
        }

        public String getDesc() {
            return this.desc;
        }

        public String getModelRef() {
            return this.modelRef;
        }

        public String getParameterType() {
            return this.parameterType;
        }

        public Boolean getRequire() {
            return this.require;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setDesc(String desc) {
            this.desc = desc;
        }

        public void setModelRef(String modelRef) {
            this.modelRef = modelRef;
        }

        public void setParameterType(String parameterType) {
            this.parameterType = parameterType;
        }

        public void setRequire(Boolean require) {
            this.require = require;
        }

        @Override
        public boolean equals(Object o) {
            if (o == this) {
                return true;
            } else if (!(o instanceof SwaggerProperties.GlobalOperationParameter)) {
                return false;
            } else {
                SwaggerProperties.GlobalOperationParameter other = (SwaggerProperties.GlobalOperationParameter)o;
                if (!other.canEqual(this)) {
                    return false;
                } else {
                    label71: {
                        Object this$name = this.getName();
                        Object other$name = other.getName();
                        if (this$name == null) {
                            if (other$name == null) {
                                break label71;
                            }
                        } else if (this$name.equals(other$name)) {
                            break label71;
                        }

                        return false;
                    }

                    Object this$desc = this.getDesc();
                    Object other$desc = other.getDesc();
                    if (this$desc == null) {
                        if (other$desc != null) {
                            return false;
                        }
                    } else if (!this$desc.equals(other$desc)) {
                        return false;
                    }

                    label57: {
                        Object this$modelRef = this.getModelRef();
                        Object other$modelRef = other.getModelRef();
                        if (this$modelRef == null) {
                            if (other$modelRef == null) {
                                break label57;
                            }
                        } else if (this$modelRef.equals(other$modelRef)) {
                            break label57;
                        }

                        return false;
                    }

                    Object this$parameterType = this.getParameterType();
                    Object other$parameterType = other.getParameterType();
                    if (this$parameterType == null) {
                        if (other$parameterType != null) {
                            return false;
                        }
                    } else if (!this$parameterType.equals(other$parameterType)) {
                        return false;
                    }

                    Object this$require = this.getRequire();
                    Object other$require = other.getRequire();
                    if (this$require == null) {
                        if (other$require == null) {
                            return true;
                        }
                    } else if (this$require.equals(other$require)) {
                        return true;
                    }

                    return false;
                }
            }
        }

        protected boolean canEqual(Object other) {
            return other instanceof SwaggerProperties.GlobalOperationParameter;
        }

        @Override
        public int hashCode() {
            int result = 1;
            Object $name = this.getName();
            result = result * 59 + ($name == null ? 43 : $name.hashCode());
            Object $desc = this.getDesc();
            result = result * 59 + ($desc == null ? 43 : $desc.hashCode());
            Object $modelRef = this.getModelRef();
            result = result * 59 + ($modelRef == null ? 43 : $modelRef.hashCode());
            Object $parameterType = this.getParameterType();
            result = result * 59 + ($parameterType == null ? 43 : $parameterType.hashCode());
            Object $require = this.getRequire();
            result = result * 59 + ($require == null ? 43 : $require.hashCode());
            return result;
        }

        @Override
        public String toString() {
            return "SwaggerProperties.GlobalOperationParameter(name=" + this.getName() + ", desc=" + this.getDesc() + ", modelRef=" + this.getModelRef() + ", parameterType=" + this.getParameterType() + ", require=" + this.getRequire() + ")";
        }
    }

    public static class DocketInfo {
        private String title = "";
        private String desc = "";
        private String version = "";
        private String license = "";
        private String licenseUrl = "";
        private String termsOfServiceUrl = "";
        private SwaggerProperties.Contact contact = new SwaggerProperties.Contact();
        private String basePackage = "";
        private List<String> basePath = new ArrayList();
        private List<String> excludePath = new ArrayList();
        private List<SwaggerProperties.GlobalOperationParameter> globalOperationParameters;

        public DocketInfo() {
        }

        public String getTitle() {
            return this.title;
        }

        public String getDesc() {
            return this.desc;
        }

        public String getVersion() {
            return this.version;
        }

        public String getLicense() {
            return this.license;
        }

        public String getLicenseUrl() {
            return this.licenseUrl;
        }

        public String getTermsOfServiceUrl() {
            return this.termsOfServiceUrl;
        }

        public SwaggerProperties.Contact getContact() {
            return this.contact;
        }

        public String getBasePackage() {
            return this.basePackage;
        }

        public List<String> getBasePath() {
            return this.basePath;
        }

        public List<String> getExcludePath() {
            return this.excludePath;
        }

        public List<SwaggerProperties.GlobalOperationParameter> getGlobalOperationParameters() {
            return this.globalOperationParameters;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public void setDesc(String desc) {
            this.desc = desc;
        }

        public void setVersion(String version) {
            this.version = version;
        }

        public void setLicense(String license) {
            this.license = license;
        }

        public void setLicenseUrl(String licenseUrl) {
            this.licenseUrl = licenseUrl;
        }

        public void setTermsOfServiceUrl(String termsOfServiceUrl) {
            this.termsOfServiceUrl = termsOfServiceUrl;
        }

        public void setContact(SwaggerProperties.Contact contact) {
            this.contact = contact;
        }

        public void setBasePackage(String basePackage) {
            this.basePackage = basePackage;
        }

        public void setBasePath(List<String> basePath) {
            this.basePath = basePath;
        }

        public void setExcludePath(List<String> excludePath) {
            this.excludePath = excludePath;
        }

        public void setGlobalOperationParameters(List<SwaggerProperties.GlobalOperationParameter> globalOperationParameters) {
            this.globalOperationParameters = globalOperationParameters;
        }

        @Override
        public boolean equals(Object o) {
            if (o == this) {
                return true;
            } else if (!(o instanceof SwaggerProperties.DocketInfo)) {
                return false;
            } else {
                SwaggerProperties.DocketInfo other = (SwaggerProperties.DocketInfo)o;
                if (!other.canEqual(this)) {
                    return false;
                } else {
                    label143: {
                        Object this$title = this.getTitle();
                        Object other$title = other.getTitle();
                        if (this$title == null) {
                            if (other$title == null) {
                                break label143;
                            }
                        } else if (this$title.equals(other$title)) {
                            break label143;
                        }

                        return false;
                    }

                    Object this$desc = this.getDesc();
                    Object other$desc = other.getDesc();
                    if (this$desc == null) {
                        if (other$desc != null) {
                            return false;
                        }
                    } else if (!this$desc.equals(other$desc)) {
                        return false;
                    }

                    Object this$version = this.getVersion();
                    Object other$version = other.getVersion();
                    if (this$version == null) {
                        if (other$version != null) {
                            return false;
                        }
                    } else if (!this$version.equals(other$version)) {
                        return false;
                    }

                    label122: {
                        Object this$license = this.getLicense();
                        Object other$license = other.getLicense();
                        if (this$license == null) {
                            if (other$license == null) {
                                break label122;
                            }
                        } else if (this$license.equals(other$license)) {
                            break label122;
                        }

                        return false;
                    }

                    label115: {
                        Object this$licenseUrl = this.getLicenseUrl();
                        Object other$licenseUrl = other.getLicenseUrl();
                        if (this$licenseUrl == null) {
                            if (other$licenseUrl == null) {
                                break label115;
                            }
                        } else if (this$licenseUrl.equals(other$licenseUrl)) {
                            break label115;
                        }

                        return false;
                    }

                    Object this$termsOfServiceUrl = this.getTermsOfServiceUrl();
                    Object other$termsOfServiceUrl = other.getTermsOfServiceUrl();
                    if (this$termsOfServiceUrl == null) {
                        if (other$termsOfServiceUrl != null) {
                            return false;
                        }
                    } else if (!this$termsOfServiceUrl.equals(other$termsOfServiceUrl)) {
                        return false;
                    }

                    Object this$contact = this.getContact();
                    Object other$contact = other.getContact();
                    if (this$contact == null) {
                        if (other$contact != null) {
                            return false;
                        }
                    } else if (!this$contact.equals(other$contact)) {
                        return false;
                    }

                    label94: {
                        Object this$basePackage = this.getBasePackage();
                        Object other$basePackage = other.getBasePackage();
                        if (this$basePackage == null) {
                            if (other$basePackage == null) {
                                break label94;
                            }
                        } else if (this$basePackage.equals(other$basePackage)) {
                            break label94;
                        }

                        return false;
                    }

                    label87: {
                        Object this$basePath = this.getBasePath();
                        Object other$basePath = other.getBasePath();
                        if (this$basePath == null) {
                            if (other$basePath == null) {
                                break label87;
                            }
                        } else if (this$basePath.equals(other$basePath)) {
                            break label87;
                        }

                        return false;
                    }

                    Object this$excludePath = this.getExcludePath();
                    Object other$excludePath = other.getExcludePath();
                    if (this$excludePath == null) {
                        if (other$excludePath != null) {
                            return false;
                        }
                    } else if (!this$excludePath.equals(other$excludePath)) {
                        return false;
                    }

                    Object this$globalOperationParameters = this.getGlobalOperationParameters();
                    Object other$globalOperationParameters = other.getGlobalOperationParameters();
                    if (this$globalOperationParameters == null) {
                        if (other$globalOperationParameters != null) {
                            return false;
                        }
                    } else if (!this$globalOperationParameters.equals(other$globalOperationParameters)) {
                        return false;
                    }

                    return true;
                }
            }
        }

        protected boolean canEqual(Object other) {
            return other instanceof SwaggerProperties.DocketInfo;
        }

        @Override
        public int hashCode() {
            int result = 1;
            Object $title = this.getTitle();
            result = result * 59 + ($title == null ? 43 : $title.hashCode());
            Object $desc = this.getDesc();
            result = result * 59 + ($desc == null ? 43 : $desc.hashCode());
            Object $version = this.getVersion();
            result = result * 59 + ($version == null ? 43 : $version.hashCode());
            Object $license = this.getLicense();
            result = result * 59 + ($license == null ? 43 : $license.hashCode());
            Object $licenseUrl = this.getLicenseUrl();
            result = result * 59 + ($licenseUrl == null ? 43 : $licenseUrl.hashCode());
            Object $termsOfServiceUrl = this.getTermsOfServiceUrl();
            result = result * 59 + ($termsOfServiceUrl == null ? 43 : $termsOfServiceUrl.hashCode());
            Object $contact = this.getContact();
            result = result * 59 + ($contact == null ? 43 : $contact.hashCode());
            Object $basePackage = this.getBasePackage();
            result = result * 59 + ($basePackage == null ? 43 : $basePackage.hashCode());
            Object $basePath = this.getBasePath();
            result = result * 59 + ($basePath == null ? 43 : $basePath.hashCode());
            Object $excludePath = this.getExcludePath();
            result = result * 59 + ($excludePath == null ? 43 : $excludePath.hashCode());
            Object $globalOperationParameters = this.getGlobalOperationParameters();
            result = result * 59 + ($globalOperationParameters == null ? 43 : $globalOperationParameters.hashCode());
            return result;
        }

        @Override
        public String toString() {
            return "SwaggerProperties.DocketInfo(title=" + this.getTitle() + ", desc=" + this.getDesc() + ", version=" + this.getVersion() + ", license=" + this.getLicense() + ", licenseUrl=" + this.getLicenseUrl() + ", termsOfServiceUrl=" + this.getTermsOfServiceUrl() + ", contact=" + this.getContact() + ", basePackage=" + this.getBasePackage() + ", basePath=" + this.getBasePath() + ", excludePath=" + this.getExcludePath() + ", globalOperationParameters=" + this.getGlobalOperationParameters() + ")";
        }
    }
}
