package com.acme.finance.credit.exposure.audit;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A exposure audit. Its code is unique within a tenant. */
public final class ExposureAudit {
    private final String code;
    private final String label;
    private final Map<String, String> attributes;
    private final String reviewer;
    private final String locale;
    private final double approvalLimit;
    private final String externalRef;
    private final double discount;
    private final double rate;
    private ExposureAuditStatus status;

    public ExposureAudit(
            String code,
            String label,
            Map<String, String> attributes,
            String reviewer,
            String locale,
            double approvalLimit,
            String externalRef,
            double discount,
            double rate,
            ExposureAuditStatus status) {
        this.code = code;
        this.label = label;
        this.attributes = attributes;
        this.reviewer = reviewer;
        this.locale = locale;
        this.approvalLimit = approvalLimit;
        this.externalRef = externalRef;
        this.discount = discount;
        this.rate = rate;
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

    public String getReviewer() {
        return reviewer;
    }

    public String getLocale() {
        return locale;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getDiscount() {
        return discount;
    }

    public double getRate() {
        return rate;
    }

    public ExposureAuditStatus getStatus() {
        return status;
    }

    public void setStatus(ExposureAuditStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ExposureAuditStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ExposureAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("exposure audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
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

    public double adjustedLoad() {
        return Math.round(discount * rate * 100.0) / 100.0;
    }

    public ExposureAudit copy() {
        return new ExposureAudit(
                code,
                label,
                attributes,
                reviewer,
                locale,
                approvalLimit,
                externalRef,
                discount,
                rate,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
