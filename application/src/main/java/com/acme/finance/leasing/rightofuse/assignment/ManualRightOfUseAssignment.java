package com.acme.finance.leasing.rightofuse.assignment;

import com.acme.finance.kit.text.Text;

/** A manual right of use assignment. Its code is unique within a tenant. */
public final class ManualRightOfUseAssignment {
    private final String code;
    private String title;
    private int bookingDate;
    private String invoiceRef;
    private int priority;
    private final double exposure;
    private int batchSize;
    private final int durationMinutes;
    private ManualRightOfUseAssignmentStatus status;

    public ManualRightOfUseAssignment(
            String code,
            String title,
            int bookingDate,
            String invoiceRef,
            int priority,
            double exposure,
            int batchSize,
            int durationMinutes,
            ManualRightOfUseAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.bookingDate = bookingDate;
        this.invoiceRef = invoiceRef;
        this.priority = priority;
        this.exposure = exposure;
        this.batchSize = batchSize;
        this.durationMinutes = durationMinutes;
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

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public double getExposure() {
        return exposure;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public ManualRightOfUseAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(ManualRightOfUseAssignmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ManualRightOfUseAssignmentStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ManualRightOfUseAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual right of use assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedExposure() {
        return Math.round(((double) priority - (double) durationMinutes) * 100.0) / 100.0;
    }

    public ManualRightOfUseAssignment copy() {
        return new ManualRightOfUseAssignment(
                code,
                title,
                bookingDate,
                invoiceRef,
                priority,
                exposure,
                batchSize,
                durationMinutes,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
