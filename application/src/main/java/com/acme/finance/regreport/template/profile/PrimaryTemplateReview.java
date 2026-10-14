package com.acme.finance.regreport.template.profile;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A primary template review as the template team keeps it. */
public final class PrimaryTemplateReview {
    private final String code;
    private final String label;
    private final Map<String, String> attributes;
    private final double maximum;
    private final String region;
    private double ratio;
    private int endsAt;
    private String glAccount;
    private final double discount;
    private int version;
    private final String checksum;
    private PrimaryTemplateReviewStatus status;

    public PrimaryTemplateReview(
            String code,
            String label,
            Map<String, String> attributes,
            double maximum,
            String region,
            double ratio,
            int endsAt,
            String glAccount,
            double discount,
            int version,
            String checksum,
            PrimaryTemplateReviewStatus status) {
        this.code = code;
        this.label = label;
        this.attributes = attributes;
        this.maximum = maximum;
        this.region = region;
        this.ratio = ratio;
        this.endsAt = endsAt;
        this.glAccount = glAccount;
        this.discount = discount;
        this.version = version;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getRegion() {
        return region;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public double getDiscount() {
        return discount;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getChecksum() {
        return checksum;
    }

    public PrimaryTemplateReviewStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryTemplateReviewStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PrimaryTemplateReviewStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == PrimaryTemplateReviewStatus.IN_PROGRESS || next == PrimaryTemplateReviewStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PrimaryTemplateReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary template review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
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

    public double effectiveValue() {
        return Math.round(ratio * maximum * 100.0) / 100.0;
    }

    public PrimaryTemplateReview copy() {
        return new PrimaryTemplateReview(
                code,
                label,
                attributes,
                maximum,
                region,
                ratio,
                endsAt,
                glAccount,
                discount,
                version,
                checksum,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
