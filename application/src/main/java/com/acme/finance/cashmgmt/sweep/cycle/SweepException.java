package com.acme.finance.cashmgmt.sweep.cycle;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a sweep exception and its current status. */
public final class SweepException {
    private final String code;
    private final String name;
    private final int capacity;
    private final String checksum;
    private int startsAt;
    private final int updatedAt;
    private final int batchSize;
    private final String notes;
    private int version;
    private final String locale;
    private final List<String> tags;
    private SweepExceptionStatus status;

    public SweepException(
            String code,
            String name,
            int capacity,
            String checksum,
            int startsAt,
            int updatedAt,
            int batchSize,
            String notes,
            int version,
            String locale,
            List<String> tags,
            SweepExceptionStatus status) {
        this.code = code;
        this.name = name;
        this.capacity = capacity;
        this.checksum = checksum;
        this.startsAt = startsAt;
        this.updatedAt = updatedAt;
        this.batchSize = batchSize;
        this.notes = notes;
        this.version = version;
        this.locale = locale;
        this.tags = tags;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getNotes() {
        return notes;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getLocale() {
        return locale;
    }

    public List<String> getTags() {
        return tags;
    }

    public SweepExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(SweepExceptionStatus status) {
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

    public boolean canMoveTo(SweepExceptionStatus next) {
        switch (status) {
            case NEW -> {
                return next == SweepExceptionStatus.DONE || next == SweepExceptionStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == SweepExceptionStatus.DONE || next == SweepExceptionStatus.FAILED;
            }
            case DONE -> {
                return next == SweepExceptionStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(SweepExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveLoad() {
        return Math.round(((double) capacity - (double) updatedAt) * 100.0) / 100.0;
    }

    public SweepException copy() {
        return new SweepException(
                code,
                name,
                capacity,
                checksum,
                startsAt,
                updatedAt,
                batchSize,
                notes,
                version,
                locale,
                tags,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
