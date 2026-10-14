package com.acme.finance.closeops.reconciliation.checkpoint;

import com.acme.finance.kit.text.Text;

/** A reconciliation ledger as the reconciliation team keeps it. */
public final class ReconciliationLedger {
    private final String code;
    private String name;
    private final double principal;
    private final double taxRate;
    private final String locale;
    private final int windowDays;
    private double minimum;
    private final boolean archived;
    private ReconciliationLedgerStatus status;

    public ReconciliationLedger(
            String code,
            String name,
            double principal,
            double taxRate,
            String locale,
            int windowDays,
            double minimum,
            boolean archived,
            ReconciliationLedgerStatus status) {
        this.code = code;
        this.name = name;
        this.principal = principal;
        this.taxRate = taxRate;
        this.locale = locale;
        this.windowDays = windowDays;
        this.minimum = minimum;
        this.archived = archived;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getLocale() {
        return locale;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public boolean isArchived() {
        return archived;
    }

    public ReconciliationLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationLedgerStatus status) {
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

    public boolean canMoveTo(ReconciliationLedgerStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ReconciliationLedgerStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                return next == ReconciliationLedgerStatus.IN_PROGRESS || next == ReconciliationLedgerStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == ReconciliationLedgerStatus.COMPLETED || next == ReconciliationLedgerStatus.CANCELLED;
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

    public void moveTo(ReconciliationLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double netLoad() {
        return Math.round((taxRate + (double) windowDays) * 100.0) / 100.0;
    }

    public ReconciliationLedger copy() {
        return new ReconciliationLedger(code, name, principal, taxRate, locale, windowDays, minimum, archived, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
