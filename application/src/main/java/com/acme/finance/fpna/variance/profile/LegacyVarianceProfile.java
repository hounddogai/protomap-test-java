package com.acme.finance.fpna.variance.profile;

import com.acme.finance.kit.text.Text;

/** A legacy variance profile. Its code is unique within a tenant. */
public final class LegacyVarianceProfile {
    private final String code;
    private final String title;
    private final String summary;
    private final double ceiling;
    private final String counterparty;
    private final String invoiceRef;
    private final int capacity;
    private final String channel;
    private final String unit;
    private LegacyVarianceProfileStatus status;

    public LegacyVarianceProfile(
            String code,
            String title,
            String summary,
            double ceiling,
            String counterparty,
            String invoiceRef,
            int capacity,
            String channel,
            String unit,
            LegacyVarianceProfileStatus status) {
        this.code = code;
        this.title = title;
        this.summary = summary;
        this.ceiling = ceiling;
        this.counterparty = counterparty;
        this.invoiceRef = invoiceRef;
        this.capacity = capacity;
        this.channel = channel;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getSummary() {
        return summary;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getChannel() {
        return channel;
    }

    public String getUnit() {
        return unit;
    }

    public LegacyVarianceProfileStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyVarianceProfileStatus status) {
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

    public boolean canMoveTo(LegacyVarianceProfileStatus next) {
        switch (status) {
            case NEW -> {
                return next == LegacyVarianceProfileStatus.RUNNING || next == LegacyVarianceProfileStatus.DONE;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(LegacyVarianceProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy variance profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "legacy variance profile", code);
    }

    public double effectiveTotal() {
        return Math.round((ceiling - (double) capacity) * 100.0) / 100.0;
    }

    public LegacyVarianceProfile copy() {
        return new LegacyVarianceProfile(
                code,
                title,
                summary,
                ceiling,
                counterparty,
                invoiceRef,
                capacity,
                channel,
                unit,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
