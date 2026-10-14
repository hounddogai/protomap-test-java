package com.acme.finance.revrec.billing.segment;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One billing draft, with what the planners need to act on it. */
public final class BillingDraft {
    private String code;
    private String label;
    private final double cost;
    private String category;
    private final Map<String, String> attributes;
    private final String summary;
    private final String fiscalPeriod;
    private final String segment;
    private final int tenorDays;
    private final String country;
    private final double approvalLimit;
    private BillingDraftStatus status;

    public BillingDraft(
            String code,
            String label,
            double cost,
            String category,
            Map<String, String> attributes,
            String summary,
            String fiscalPeriod,
            String segment,
            int tenorDays,
            String country,
            double approvalLimit,
            BillingDraftStatus status) {
        this.code = code;
        this.label = label;
        this.cost = cost;
        this.category = category;
        this.attributes = attributes;
        this.summary = summary;
        this.fiscalPeriod = fiscalPeriod;
        this.segment = segment;
        this.tenorDays = tenorDays;
        this.country = country;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getCost() {
        return cost;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getSummary() {
        return summary;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getSegment() {
        return segment;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getCountry() {
        return country;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public BillingDraftStatus getStatus() {
        return status;
    }

    public void setStatus(BillingDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BillingDraftStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == BillingDraftStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == BillingDraftStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(BillingDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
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

    public double effectiveLoad() {
        return Math.round((cost + approvalLimit) * 100.0) / 100.0;
    }

    public BillingDraft copy() {
        return new BillingDraft(
                code,
                label,
                cost,
                category,
                attributes,
                summary,
                fiscalPeriod,
                segment,
                tenorDays,
                country,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
