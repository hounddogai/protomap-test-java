package com.acme.finance.closeops.journal.journalpreference;

import com.acme.finance.kit.text.Text;

/** The record of a manual journal adjustment and its current status. */
public final class ManualJournalAdjustment {
    private String code;
    private final String name;
    private final double score;
    private final double rate;
    private final boolean visible;
    private int quantity;
    private ManualJournalAdjustmentStatus status;

    public ManualJournalAdjustment(
            String code,
            String name,
            double score,
            double rate,
            boolean visible,
            int quantity,
            ManualJournalAdjustmentStatus status) {
        this.code = code;
        this.name = name;
        this.score = score;
        this.rate = rate;
        this.visible = visible;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public double getScore() {
        return score;
    }

    public double getRate() {
        return rate;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public ManualJournalAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(ManualJournalAdjustmentStatus status) {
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

    public boolean canMoveTo(ManualJournalAdjustmentStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == ManualJournalAdjustmentStatus.RUNNING || next == ManualJournalAdjustmentStatus.DONE;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == ManualJournalAdjustmentStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ManualJournalAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual journal adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double effectiveLoad() {
        return Math.round((rate + (double) quantity) * 100.0) / 100.0;
    }

    public ManualJournalAdjustment copy() {
        return new ManualJournalAdjustment(code, name, score, rate, visible, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
