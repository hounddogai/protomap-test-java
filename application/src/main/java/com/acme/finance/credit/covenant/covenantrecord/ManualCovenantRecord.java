package com.acme.finance.credit.covenant.covenantrecord;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A manual covenant record as the covenant team keeps it. */
public final class ManualCovenantRecord {
    private final String code;
    private String title;
    private final int capacity;
    private final List<String> tags;
    private final int batchSize;
    private final double interestRate;
    private final int durationMinutes;
    private ManualCovenantRecordStatus status;

    public ManualCovenantRecord(
            String code,
            String title,
            int capacity,
            List<String> tags,
            int batchSize,
            double interestRate,
            int durationMinutes,
            ManualCovenantRecordStatus status) {
        this.code = code;
        this.title = title;
        this.capacity = capacity;
        this.tags = tags;
        this.batchSize = batchSize;
        this.interestRate = interestRate;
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

    public int getCapacity() {
        return capacity;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public ManualCovenantRecordStatus getStatus() {
        return status;
    }

    public void setStatus(ManualCovenantRecordStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ManualCovenantRecordStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ManualCovenantRecordStatus.IN_PROGRESS || next == ManualCovenantRecordStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == ManualCovenantRecordStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ManualCovenantRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual covenant record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "manual covenant record", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveVolume() {
        return Math.round((double) capacity * (double) batchSize * 100.0) / 100.0;
    }

    public ManualCovenantRecord copy() {
        return new ManualCovenantRecord(code, title, capacity, tags, batchSize, interestRate, durationMinutes, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
