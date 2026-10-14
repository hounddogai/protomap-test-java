package com.acme.finance.revrec.performanceobligation.ledger;

import com.acme.finance.kit.text.Text;

/** A performance obligation ledger as the performance obligation team keeps it. */
public final class PerformanceObligationLedger {
    private final String code;
    private final String name;
    private final String title;
    private final String segment;
    private final String notes;
    private final int quantity;
    private PerformanceObligationLedgerStatus status;

    public PerformanceObligationLedger(
            String code,
            String name,
            String title,
            String segment,
            String notes,
            int quantity,
            PerformanceObligationLedgerStatus status) {
        this.code = code;
        this.name = name;
        this.title = title;
        this.segment = segment;
        this.notes = notes;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getTitle() {
        return title;
    }

    public String getSegment() {
        return segment;
    }

    public String getNotes() {
        return notes;
    }

    public int getQuantity() {
        return quantity;
    }

    public PerformanceObligationLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(PerformanceObligationLedgerStatus status) {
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

    public boolean canMoveTo(PerformanceObligationLedgerStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == PerformanceObligationLedgerStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PerformanceObligationLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("performance obligation ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public PerformanceObligationLedger copy() {
        return new PerformanceObligationLedger(code, name, title, segment, notes, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
