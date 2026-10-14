package com.acme.finance.revrec.standaloneprice.window;

import com.acme.finance.kit.text.Text;

/** One standalone price schedule, with what the planners need to act on it. */
public final class StandalonePriceSchedule {
    private String code;
    private String title;
    private String invoiceRef;
    private final boolean visible;
    private final int sequence;
    private double minimum;
    private StandalonePriceScheduleStatus status;

    public StandalonePriceSchedule(
            String code,
            String title,
            String invoiceRef,
            boolean visible,
            int sequence,
            double minimum,
            StandalonePriceScheduleStatus status) {
        this.code = code;
        this.title = title;
        this.invoiceRef = invoiceRef;
        this.visible = visible;
        this.sequence = sequence;
        this.minimum = minimum;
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

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getSequence() {
        return sequence;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public StandalonePriceScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePriceScheduleStatus status) {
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

    public boolean canMoveTo(StandalonePriceScheduleStatus next) {
        switch (status) {
            case CREATED -> {
                return next == StandalonePriceScheduleStatus.VALIDATED || next == StandalonePriceScheduleStatus.PUBLISHED;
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
                return next == StandalonePriceScheduleStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(StandalonePriceScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double effectiveLoad() {
        return Math.round(minimum * (double) sequence * 100.0) / 100.0;
    }

    public StandalonePriceSchedule copy() {
        return new StandalonePriceSchedule(code, title, invoiceRef, visible, sequence, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
