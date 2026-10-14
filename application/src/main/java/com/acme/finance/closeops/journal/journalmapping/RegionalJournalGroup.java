package com.acme.finance.closeops.journal.journalmapping;

import com.acme.finance.kit.text.Text;

/** A regional journal group. Its code is unique within a tenant. */
public final class RegionalJournalGroup {
    private String code;
    private String label;
    private final double budget;
    private double amount;
    private double weight;
    private final int bookingDate;
    private String invoiceRef;
    private final double margin;
    private RegionalJournalGroupStatus status;

    public RegionalJournalGroup(
            String code,
            String label,
            double budget,
            double amount,
            double weight,
            int bookingDate,
            String invoiceRef,
            double margin,
            RegionalJournalGroupStatus status) {
        this.code = code;
        this.label = label;
        this.budget = budget;
        this.amount = amount;
        this.weight = weight;
        this.bookingDate = bookingDate;
        this.invoiceRef = invoiceRef;
        this.margin = margin;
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

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public double getMargin() {
        return margin;
    }

    public RegionalJournalGroupStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalJournalGroupStatus status) {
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

    public boolean canMoveTo(RegionalJournalGroupStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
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

    public void moveTo(RegionalJournalGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional journal group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "regional journal group", code);
    }

    public double weightedTotal() {
        return Math.round((weight - amount) * 100.0) / 100.0;
    }

    public RegionalJournalGroup copy() {
        return new RegionalJournalGroup(code, label, budget, amount, weight, bookingDate, invoiceRef, margin, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
