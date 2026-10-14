package com.acme.finance.leasing.rightofuse.draft;

import com.acme.finance.kit.text.Text;

/** A right of use draft as the right of use team keeps it. */
public final class RightOfUseDraft {
    private final String code;
    private final String name;
    private final int valueDate;
    private String invoiceRef;
    private String category;
    private int windowDays;
    private final int capacity;
    private final String channel;
    private final double margin;
    private final int tenorDays;
    private final double minimum;
    private RightOfUseDraftStatus status;

    public RightOfUseDraft(
            String code,
            String name,
            int valueDate,
            String invoiceRef,
            String category,
            int windowDays,
            int capacity,
            String channel,
            double margin,
            int tenorDays,
            double minimum,
            RightOfUseDraftStatus status) {
        this.code = code;
        this.name = name;
        this.valueDate = valueDate;
        this.invoiceRef = invoiceRef;
        this.category = category;
        this.windowDays = windowDays;
        this.capacity = capacity;
        this.channel = channel;
        this.margin = margin;
        this.tenorDays = tenorDays;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getChannel() {
        return channel;
    }

    public double getMargin() {
        return margin;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getMinimum() {
        return minimum;
    }

    public RightOfUseDraftStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseDraftStatus status) {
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

    public boolean canMoveTo(RightOfUseDraftStatus next) {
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
                return next == RightOfUseDraftStatus.READY || next == RightOfUseDraftStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == RightOfUseDraftStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(RightOfUseDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "right of use draft", code);
    }

    public double netTotal() {
        return Math.round(((double) tenorDays + (double) capacity) * 100.0) / 100.0;
    }

    public RightOfUseDraft copy() {
        return new RightOfUseDraft(
                code,
                name,
                valueDate,
                invoiceRef,
                category,
                windowDays,
                capacity,
                channel,
                margin,
                tenorDays,
                minimum,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
