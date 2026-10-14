package com.acme.finance.leasing.rightofuse.manifest;

import com.acme.finance.kit.text.Text;

/** The record of a adaptive right of use target and its current status. */
public final class AdaptiveRightOfUseTarget {
    private String code;
    private final String label;
    private final boolean approved;
    private String summary;
    private String phone;
    private final double amount;
    private int createdAt;
    private final double taxRate;
    private AdaptiveRightOfUseTargetStatus status;

    public AdaptiveRightOfUseTarget(
            String code,
            String label,
            boolean approved,
            String summary,
            String phone,
            double amount,
            int createdAt,
            double taxRate,
            AdaptiveRightOfUseTargetStatus status) {
        this.code = code;
        this.label = label;
        this.approved = approved;
        this.summary = summary;
        this.phone = phone;
        this.amount = amount;
        this.createdAt = createdAt;
        this.taxRate = taxRate;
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

    public boolean isApproved() {
        return approved;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public double getAmount() {
        return amount;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public AdaptiveRightOfUseTargetStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveRightOfUseTargetStatus status) {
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

    public boolean canMoveTo(AdaptiveRightOfUseTargetStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == AdaptiveRightOfUseTargetStatus.SUSPENDED || next == AdaptiveRightOfUseTargetStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == AdaptiveRightOfUseTargetStatus.SUSPENDED || next == AdaptiveRightOfUseTargetStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == AdaptiveRightOfUseTargetStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveRightOfUseTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive right of use target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveVolume() {
        return Math.round(taxRate * (double) createdAt * 100.0) / 100.0;
    }

    public AdaptiveRightOfUseTarget copy() {
        return new AdaptiveRightOfUseTarget(code, label, approved, summary, phone, amount, createdAt, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
