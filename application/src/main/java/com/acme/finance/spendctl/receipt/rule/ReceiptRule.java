package com.acme.finance.spendctl.receipt.rule;

import com.acme.finance.kit.text.Text;

/** A receipt rule as the receipt team keeps it. */
public final class ReceiptRule {
    private String code;
    private String title;
    private final double threshold;
    private final String unit;
    private final String region;
    private final String costCenter;
    private final boolean archived;
    private final double floorValue;
    private final String glAccount;
    private final double budget;
    private ReceiptRuleStatus status;

    public ReceiptRule(
            String code,
            String title,
            double threshold,
            String unit,
            String region,
            String costCenter,
            boolean archived,
            double floorValue,
            String glAccount,
            double budget,
            ReceiptRuleStatus status) {
        this.code = code;
        this.title = title;
        this.threshold = threshold;
        this.unit = unit;
        this.region = region;
        this.costCenter = costCenter;
        this.archived = archived;
        this.floorValue = floorValue;
        this.glAccount = glAccount;
        this.budget = budget;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getUnit() {
        return unit;
    }

    public String getRegion() {
        return region;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getBudget() {
        return budget;
    }

    public ReceiptRuleStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptRuleStatus status) {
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

    public boolean canMoveTo(ReceiptRuleStatus next) {
        switch (status) {
            case NEW -> {
                return next == ReceiptRuleStatus.QUEUED || next == ReceiptRuleStatus.RUNNING;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == ReceiptRuleStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ReceiptRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "receipt rule", code);
    }

    public double effectiveExposure() {
        return Math.round((budget + threshold) * 100.0) / 100.0;
    }

    public ReceiptRule copy() {
        return new ReceiptRule(
                code,
                title,
                threshold,
                unit,
                region,
                costCenter,
                archived,
                floorValue,
                glAccount,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
