package com.acme.finance.cashmgmt.pool.segment;

import com.acme.finance.kit.text.Text;

/** The record of a weighted pool assignment and its current status. */
public final class WeightedPoolAssignment {
    private final String code;
    private final String name;
    private final double ratio;
    private int version;
    private final double threshold;
    private final String category;
    private final String invoiceRef;
    private final String channel;
    private final double discount;
    private final int quantity;
    private final double margin;
    private WeightedPoolAssignmentStatus status;

    public WeightedPoolAssignment(
            String code,
            String name,
            double ratio,
            int version,
            double threshold,
            String category,
            String invoiceRef,
            String channel,
            double discount,
            int quantity,
            double margin,
            WeightedPoolAssignmentStatus status) {
        this.code = code;
        this.name = name;
        this.ratio = ratio;
        this.version = version;
        this.threshold = threshold;
        this.category = category;
        this.invoiceRef = invoiceRef;
        this.channel = channel;
        this.discount = discount;
        this.quantity = quantity;
        this.margin = margin;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getRatio() {
        return ratio;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getCategory() {
        return category;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getChannel() {
        return channel;
    }

    public double getDiscount() {
        return discount;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getMargin() {
        return margin;
    }

    public WeightedPoolAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedPoolAssignmentStatus status) {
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

    public boolean canMoveTo(WeightedPoolAssignmentStatus next) {
        switch (status) {
            case NEW -> {
                return next == WeightedPoolAssignmentStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == WeightedPoolAssignmentStatus.DONE || next == WeightedPoolAssignmentStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedPoolAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted pool assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "weighted pool assignment", code);
    }

    public double netVolume() {
        return Math.round((double) quantity * threshold * 100.0) / 100.0;
    }

    public WeightedPoolAssignment copy() {
        return new WeightedPoolAssignment(
                code,
                name,
                ratio,
                version,
                threshold,
                category,
                invoiceRef,
                channel,
                discount,
                quantity,
                margin,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
