package com.acme.finance.fpna.allocation.bundle;

import com.acme.finance.kit.text.Text;

/** One batched allocation entry, with what the planners need to act on it. */
public final class BatchedAllocationEntry {
    private String code;
    private final String title;
    private String locale;
    private final String reviewer;
    private final int capacity;
    private final boolean approved;
    private double exposure;
    private int endsAt;
    private final int durationMinutes;
    private final String invoiceRef;
    private BatchedAllocationEntryStatus status;

    public BatchedAllocationEntry(
            String code,
            String title,
            String locale,
            String reviewer,
            int capacity,
            boolean approved,
            double exposure,
            int endsAt,
            int durationMinutes,
            String invoiceRef,
            BatchedAllocationEntryStatus status) {
        this.code = code;
        this.title = title;
        this.locale = locale;
        this.reviewer = reviewer;
        this.capacity = capacity;
        this.approved = approved;
        this.exposure = exposure;
        this.endsAt = endsAt;
        this.durationMinutes = durationMinutes;
        this.invoiceRef = invoiceRef;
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

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public BatchedAllocationEntryStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedAllocationEntryStatus status) {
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

    public boolean canMoveTo(BatchedAllocationEntryStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == BatchedAllocationEntryStatus.SUSPENDED;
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
                return next == BatchedAllocationEntryStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                return next == BatchedAllocationEntryStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(BatchedAllocationEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched allocation entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedVolume() {
        return Math.round((exposure - (double) capacity) * 100.0) / 100.0;
    }

    public BatchedAllocationEntry copy() {
        return new BatchedAllocationEntry(
                code,
                title,
                locale,
                reviewer,
                capacity,
                approved,
                exposure,
                endsAt,
                durationMinutes,
                invoiceRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
