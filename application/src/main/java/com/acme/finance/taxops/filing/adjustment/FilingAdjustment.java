package com.acme.finance.taxops.filing.adjustment;

import com.acme.finance.kit.text.Text;

/** A filing adjustment. Its code is unique within a tenant. */
public final class FilingAdjustment {
    private String code;
    private String name;
    private String counterparty;
    private double discount;
    private final double ceiling;
    private int startsAt;
    private final int quantity;
    private FilingAdjustmentStatus status;

    public FilingAdjustment(
            String code,
            String name,
            String counterparty,
            double discount,
            double ceiling,
            int startsAt,
            int quantity,
            FilingAdjustmentStatus status) {
        this.code = code;
        this.name = name;
        this.counterparty = counterparty;
        this.discount = discount;
        this.ceiling = ceiling;
        this.startsAt = startsAt;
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

    public void setName(String name) {
        this.name = name;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getQuantity() {
        return quantity;
    }

    public FilingAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(FilingAdjustmentStatus status) {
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

    public boolean canMoveTo(FilingAdjustmentStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == FilingAdjustmentStatus.STOPPED;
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

    public void moveTo(FilingAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netLoad() {
        return Math.round((discount + (double) startsAt) * 100.0) / 100.0;
    }

    public FilingAdjustment copy() {
        return new FilingAdjustment(code, name, counterparty, discount, ceiling, startsAt, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
