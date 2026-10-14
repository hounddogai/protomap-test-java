package com.acme.finance.cashmgmt.cashposition.preference;

import com.acme.finance.kit.text.Text;

/** The record of a cash position preference and its current status. */
public final class CashPositionPreference {
    private final String code;
    private final String label;
    private String unit;
    private int tenorDays;
    private final String costCenter;
    private final String category;
    private final double approvalLimit;
    private final String fiscalPeriod;
    private double threshold;
    private final String glAccount;
    private CashPositionPreferenceStatus status;

    public CashPositionPreference(
            String code,
            String label,
            String unit,
            int tenorDays,
            String costCenter,
            String category,
            double approvalLimit,
            String fiscalPeriod,
            double threshold,
            String glAccount,
            CashPositionPreferenceStatus status) {
        this.code = code;
        this.label = label;
        this.unit = unit;
        this.tenorDays = tenorDays;
        this.costCenter = costCenter;
        this.category = category;
        this.approvalLimit = approvalLimit;
        this.fiscalPeriod = fiscalPeriod;
        this.threshold = threshold;
        this.glAccount = glAccount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getCategory() {
        return category;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public CashPositionPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionPreferenceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CashPositionPreferenceStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == CashPositionPreferenceStatus.READY || next == CashPositionPreferenceStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CashPositionPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double weightedVolume() {
        return Math.round(approvalLimit * threshold * 100.0) / 100.0;
    }

    public CashPositionPreference copy() {
        return new CashPositionPreference(
                code,
                label,
                unit,
                tenorDays,
                costCenter,
                category,
                approvalLimit,
                fiscalPeriod,
                threshold,
                glAccount,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
