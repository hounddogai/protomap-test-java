package com.acme.finance.spendctl.policybreach.draft;

import com.acme.finance.kit.text.Text;

/** The record of a manual policy breach override and its current status. */
public final class ManualPolicyBreachOverride {
    private String code;
    private String label;
    private int windowDays;
    private final double maximum;
    private int createdAt;
    private final String phone;
    private final String currency;
    private final String contactEmail;
    private ManualPolicyBreachOverrideStatus status;

    public ManualPolicyBreachOverride(
            String code,
            String label,
            int windowDays,
            double maximum,
            int createdAt,
            String phone,
            String currency,
            String contactEmail,
            ManualPolicyBreachOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.windowDays = windowDays;
        this.maximum = maximum;
        this.createdAt = createdAt;
        this.phone = phone;
        this.currency = currency;
        this.contactEmail = contactEmail;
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

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getPhone() {
        return phone;
    }

    public String getCurrency() {
        return currency;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public ManualPolicyBreachOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(ManualPolicyBreachOverrideStatus status) {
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

    public boolean canMoveTo(ManualPolicyBreachOverrideStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ManualPolicyBreachOverrideStatus.VALIDATED || next == ManualPolicyBreachOverrideStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == ManualPolicyBreachOverrideStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == ManualPolicyBreachOverrideStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(ManualPolicyBreachOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual policy breach override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double weightedTotal() {
        return Math.round(((double) createdAt - maximum) * 100.0) / 100.0;
    }

    public ManualPolicyBreachOverride copy() {
        return new ManualPolicyBreachOverride(
                code,
                label,
                windowDays,
                maximum,
                createdAt,
                phone,
                currency,
                contactEmail,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
