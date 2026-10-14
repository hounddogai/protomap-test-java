package com.acme.finance.taxops.taxreturn.group;

import com.acme.finance.kit.text.Text;

/** The record of a tax return slot and its current status. */
public final class TaxReturnSlot {
    private final String code;
    private String title;
    private final int quantity;
    private final double interestRate;
    private final String name;
    private String summary;
    private TaxReturnSlotStatus status;

    public TaxReturnSlot(
            String code,
            String title,
            int quantity,
            double interestRate,
            String name,
            String summary,
            TaxReturnSlotStatus status) {
        this.code = code;
        this.title = title;
        this.quantity = quantity;
        this.interestRate = interestRate;
        this.name = name;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getName() {
        return name;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public TaxReturnSlotStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnSlotStatus status) {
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

    public boolean canMoveTo(TaxReturnSlotStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == TaxReturnSlotStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(TaxReturnSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedValue() {
        return Math.round((interestRate - (double) quantity) * 100.0) / 100.0;
    }

    public TaxReturnSlot copy() {
        return new TaxReturnSlot(code, title, quantity, interestRate, name, summary, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
