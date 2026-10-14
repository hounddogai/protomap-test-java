package com.acme.finance.revrec.deferral.notice;

import com.acme.finance.kit.text.Text;

/** A deferral notice. Its code is unique within a tenant. */
public final class DeferralNotice {
    private final String code;
    private final String label;
    private final String category;
    private String unit;
    private final boolean pinned;
    private final double budget;
    private final double fxRate;
    private final double taxRate;
    private DeferralNoticeStatus status;

    public DeferralNotice(
            String code,
            String label,
            String category,
            String unit,
            boolean pinned,
            double budget,
            double fxRate,
            double taxRate,
            DeferralNoticeStatus status) {
        this.code = code;
        this.label = label;
        this.category = category;
        this.unit = unit;
        this.pinned = pinned;
        this.budget = budget;
        this.fxRate = fxRate;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getCategory() {
        return category;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getBudget() {
        return budget;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public DeferralNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralNoticeStatus status) {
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

    public boolean canMoveTo(DeferralNoticeStatus next) {
        switch (status) {
            case NEW -> {
                return next == DeferralNoticeStatus.QUEUED || next == DeferralNoticeStatus.DONE;
            }
            case QUEUED -> {
                return next == DeferralNoticeStatus.RUNNING;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == DeferralNoticeStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(DeferralNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedTotal() {
        return Math.round((budget + taxRate) * 100.0) / 100.0;
    }

    public DeferralNotice copy() {
        return new DeferralNotice(code, label, category, unit, pinned, budget, fxRate, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
