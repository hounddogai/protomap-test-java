package com.acme.finance.spendctl.spendlimit.estimate;

import com.acme.finance.kit.text.Text;

/** A spend limit metric as the spend limit team keeps it. */
public final class SpendLimitMetric {
    private String code;
    private final String title;
    private final double margin;
    private String ledgerCode;
    private String notes;
    private SpendLimitMetricStatus status;

    public SpendLimitMetric(
            String code,
            String title,
            double margin,
            String ledgerCode,
            String notes,
            SpendLimitMetricStatus status) {
        this.code = code;
        this.title = title;
        this.margin = margin;
        this.ledgerCode = ledgerCode;
        this.notes = notes;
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

    public double getMargin() {
        return margin;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public SpendLimitMetricStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitMetricStatus status) {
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

    public boolean canMoveTo(SpendLimitMetricStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == SpendLimitMetricStatus.IN_PROGRESS || next == SpendLimitMetricStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SpendLimitMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double measuredValue() {
        return margin;
    }

    public SpendLimitMetric copy() {
        return new SpendLimitMetric(code, title, margin, ledgerCode, notes, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
