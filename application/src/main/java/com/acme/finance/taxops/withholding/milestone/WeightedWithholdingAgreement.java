package com.acme.finance.taxops.withholding.milestone;

import com.acme.finance.kit.text.Text;
import java.util.List;
import java.util.Map;

/** A weighted withholding agreement. Its code is unique within a tenant. */
public final class WeightedWithholdingAgreement {
    private final String code;
    private final String label;
    private final double approvalLimit;
    private final String timezone;
    private final String glAccount;
    private final String name;
    private final String country;
    private final int priority;
    private final List<String> tags;
    private final Map<String, String> attributes;
    private final String invoiceRef;
    private WeightedWithholdingAgreementStatus status;

    public WeightedWithholdingAgreement(
            String code,
            String label,
            double approvalLimit,
            String timezone,
            String glAccount,
            String name,
            String country,
            int priority,
            List<String> tags,
            Map<String, String> attributes,
            String invoiceRef,
            WeightedWithholdingAgreementStatus status) {
        this.code = code;
        this.label = label;
        this.approvalLimit = approvalLimit;
        this.timezone = timezone;
        this.glAccount = glAccount;
        this.name = name;
        this.country = country;
        this.priority = priority;
        this.tags = tags;
        this.attributes = attributes;
        this.invoiceRef = invoiceRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public int getPriority() {
        return priority;
    }

    public List<String> getTags() {
        return tags;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public WeightedWithholdingAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedWithholdingAgreementStatus status) {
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

    public boolean canMoveTo(WeightedWithholdingAgreementStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == WeightedWithholdingAgreementStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == WeightedWithholdingAgreementStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == WeightedWithholdingAgreementStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(WeightedWithholdingAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted withholding agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "weighted withholding agreement", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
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

    public double weightedValue() {
        return Math.round(approvalLimit * (double) priority * 100.0) / 100.0;
    }

    public WeightedWithholdingAgreement copy() {
        return new WeightedWithholdingAgreement(
                code,
                label,
                approvalLimit,
                timezone,
                glAccount,
                name,
                country,
                priority,
                tags,
                attributes,
                invoiceRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
