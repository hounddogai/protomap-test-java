package com.acme.finance.investor.allocation.entry;

import com.acme.finance.kit.text.Text;

/** A allocation baseline. Its code is unique within a tenant. */
public final class AllocationBaseline {
    private final String code;
    private final String label;
    private final String channel;
    private final int batchSize;
    private final String fiscalPeriod;
    private final int limit;
    private int startsAt;
    private int version;
    private final String source;
    private final int durationMinutes;
    private AllocationBaselineStatus status;

    public AllocationBaseline(
            String code,
            String label,
            String channel,
            int batchSize,
            String fiscalPeriod,
            int limit,
            int startsAt,
            int version,
            String source,
            int durationMinutes,
            AllocationBaselineStatus status) {
        this.code = code;
        this.label = label;
        this.channel = channel;
        this.batchSize = batchSize;
        this.fiscalPeriod = fiscalPeriod;
        this.limit = limit;
        this.startsAt = startsAt;
        this.version = version;
        this.source = source;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getChannel() {
        return channel;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getLimit() {
        return limit;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getSource() {
        return source;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public AllocationBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationBaselineStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AllocationBaselineStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AllocationBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveVolume() {
        return Math.round(((double) limit - (double) durationMinutes) * 100.0) / 100.0;
    }

    public AllocationBaseline copy() {
        return new AllocationBaseline(
                code,
                label,
                channel,
                batchSize,
                fiscalPeriod,
                limit,
                startsAt,
                version,
                source,
                durationMinutes,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
