package com.acme.finance.taxops.nexus.ledger;

import com.acme.finance.kit.text.Text;

/** A scheduled nexus ledger as the nexus team keeps it. */
public final class ScheduledNexusLedger {
    private String code;
    private String label;
    private final double budget;
    private int endsAt;
    private final double amount;
    private String phone;
    private final String counterparty;
    private int graceDays;
    private final double minimum;
    private final double margin;
    private final String segment;
    private ScheduledNexusLedgerStatus status;

    public ScheduledNexusLedger(
            String code,
            String label,
            double budget,
            int endsAt,
            double amount,
            String phone,
            String counterparty,
            int graceDays,
            double minimum,
            double margin,
            String segment,
            ScheduledNexusLedgerStatus status) {
        this.code = code;
        this.label = label;
        this.budget = budget;
        this.endsAt = endsAt;
        this.amount = amount;
        this.phone = phone;
        this.counterparty = counterparty;
        this.graceDays = graceDays;
        this.minimum = minimum;
        this.margin = margin;
        this.segment = segment;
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

    public double getBudget() {
        return budget;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getAmount() {
        return amount;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getMargin() {
        return margin;
    }

    public String getSegment() {
        return segment;
    }

    public ScheduledNexusLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledNexusLedgerStatus status) {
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

    public boolean canMoveTo(ScheduledNexusLedgerStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == ScheduledNexusLedgerStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == ScheduledNexusLedgerStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledNexusLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled nexus ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netTotal() {
        return Math.round((amount - margin) * 100.0) / 100.0;
    }

    public ScheduledNexusLedger copy() {
        return new ScheduledNexusLedger(
                code,
                label,
                budget,
                endsAt,
                amount,
                phone,
                counterparty,
                graceDays,
                minimum,
                margin,
                segment,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
