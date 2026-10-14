package com.acme.finance.investor.fund.proposal;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A rolling fund tier. Its code is unique within a tenant. */
public final class RollingFundTier {
    private String code;
    private final String title;
    private int version;
    private final double exposure;
    private String locale;
    private final String externalRef;
    private final String region;
    private final Map<String, String> attributes;
    private double threshold;
    private final String contactEmail;
    private int revision;
    private RollingFundTierStatus status;

    public RollingFundTier(
            String code,
            String title,
            int version,
            double exposure,
            String locale,
            String externalRef,
            String region,
            Map<String, String> attributes,
            double threshold,
            String contactEmail,
            int revision,
            RollingFundTierStatus status) {
        this.code = code;
        this.title = title;
        this.version = version;
        this.exposure = exposure;
        this.locale = locale;
        this.externalRef = externalRef;
        this.region = region;
        this.attributes = attributes;
        this.threshold = threshold;
        this.contactEmail = contactEmail;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getExposure() {
        return exposure;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getRegion() {
        return region;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public RollingFundTierStatus getStatus() {
        return status;
    }

    public void setStatus(RollingFundTierStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingFundTierStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == RollingFundTierStatus.RUNNING;
            }
            case RUNNING -> {
                return next == RollingFundTierStatus.FAILED;
            }
            case DONE -> {
                return next == RollingFundTierStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(RollingFundTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling fund tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double weightedVolume() {
        return Math.round(((double) version + (double) revision) * 100.0) / 100.0;
    }

    public RollingFundTier copy() {
        return new RollingFundTier(
                code,
                title,
                version,
                exposure,
                locale,
                externalRef,
                region,
                attributes,
                threshold,
                contactEmail,
                revision,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
