package com.acme.finance.regreport.validation.validationtemplate;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A rolling validation policy. Its code is unique within a tenant. */
public final class RollingValidationPolicy {
    private final String code;
    private String label;
    private final Map<String, String> attributes;
    private String externalRef;
    private double taxRate;
    private final String reviewer;
    private int startsAt;
    private final String glAccount;
    private final int bookingDate;
    private final int valueDate;
    private RollingValidationPolicyStatus status;

    public RollingValidationPolicy(
            String code,
            String label,
            Map<String, String> attributes,
            String externalRef,
            double taxRate,
            String reviewer,
            int startsAt,
            String glAccount,
            int bookingDate,
            int valueDate,
            RollingValidationPolicyStatus status) {
        this.code = code;
        this.label = label;
        this.attributes = attributes;
        this.externalRef = externalRef;
        this.taxRate = taxRate;
        this.reviewer = reviewer;
        this.startsAt = startsAt;
        this.glAccount = glAccount;
        this.bookingDate = bookingDate;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getValueDate() {
        return valueDate;
    }

    public RollingValidationPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(RollingValidationPolicyStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingValidationPolicyStatus next) {
        switch (status) {
            case OPEN -> {
                return next == RollingValidationPolicyStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == RollingValidationPolicyStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(RollingValidationPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling validation policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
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

    public double weightedTotal() {
        return Math.round((taxRate - (double) startsAt) * 100.0) / 100.0;
    }

    public RollingValidationPolicy copy() {
        return new RollingValidationPolicy(
                code,
                label,
                attributes,
                externalRef,
                taxRate,
                reviewer,
                startsAt,
                glAccount,
                bookingDate,
                valueDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
