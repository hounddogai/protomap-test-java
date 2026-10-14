package com.acme.finance.cashmgmt.cashposition.template;

import com.acme.finance.kit.text.Text;

/** One cash position entry, with what the planners need to act on it. */
public final class CashPositionEntry {
    private String code;
    private final String label;
    private String reviewer;
    private final String category;
    private final String fiscalPeriod;
    private final double amount;
    private CashPositionEntryStatus status;

    public CashPositionEntry(
            String code,
            String label,
            String reviewer,
            String category,
            String fiscalPeriod,
            double amount,
            CashPositionEntryStatus status) {
        this.code = code;
        this.label = label;
        this.reviewer = reviewer;
        this.category = category;
        this.fiscalPeriod = fiscalPeriod;
        this.amount = amount;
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

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public String getCategory() {
        return category;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getAmount() {
        return amount;
    }

    public CashPositionEntryStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionEntryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CashPositionEntryStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == CashPositionEntryStatus.REVOKED || next == CashPositionEntryStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == CashPositionEntryStatus.REVOKED;
            }
            case REVOKED -> {
                return next == CashPositionEntryStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(CashPositionEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double measuredValue() {
        return amount;
    }

    public CashPositionEntry copy() {
        return new CashPositionEntry(code, label, reviewer, category, fiscalPeriod, amount, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
