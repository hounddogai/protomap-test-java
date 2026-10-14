package com.acme.finance.closeops.consolidation.review;

import com.acme.finance.kit.text.Text;

/** The record of a consolidation adjustment and its current status. */
public final class ConsolidationAdjustment {
    private String code;
    private String title;
    private final double ceiling;
    private int durationMinutes;
    private final String counterparty;
    private int quantity;
    private ConsolidationAdjustmentStatus status;

    public ConsolidationAdjustment(
            String code,
            String title,
            double ceiling,
            int durationMinutes,
            String counterparty,
            int quantity,
            ConsolidationAdjustmentStatus status) {
        this.code = code;
        this.title = title;
        this.ceiling = ceiling;
        this.durationMinutes = durationMinutes;
        this.counterparty = counterparty;
        this.quantity = quantity;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public ConsolidationAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationAdjustmentStatus status) {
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

    public boolean canMoveTo(ConsolidationAdjustmentStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ConsolidationAdjustmentStatus.WARMING;
            }
            case WARMING -> {
                return next == ConsolidationAdjustmentStatus.DRAINING;
            }
            case READY -> {
                return next == ConsolidationAdjustmentStatus.DRAINING || next == ConsolidationAdjustmentStatus.STOPPED;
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

    public void moveTo(ConsolidationAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double weightedVolume() {
        return Math.round(((double) quantity + ceiling) * 100.0) / 100.0;
    }

    public ConsolidationAdjustment copy() {
        return new ConsolidationAdjustment(code, title, ceiling, durationMinutes, counterparty, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
