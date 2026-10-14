package com.acme.finance.taxops.nexus.template;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One nexus record, with what the planners need to act on it. */
public final class NexusRecord {
    private String code;
    private final String name;
    private final String unit;
    private final boolean active;
    private int batchSize;
    private int version;
    private final String timezone;
    private final List<String> tags;
    private NexusRecordStatus status;

    public NexusRecord(
            String code,
            String name,
            String unit,
            boolean active,
            int batchSize,
            int version,
            String timezone,
            List<String> tags,
            NexusRecordStatus status) {
        this.code = code;
        this.name = name;
        this.unit = unit;
        this.active = active;
        this.batchSize = batchSize;
        this.version = version;
        this.timezone = timezone;
        this.tags = tags;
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

    public String getUnit() {
        return unit;
    }

    public boolean isActive() {
        return active;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getTimezone() {
        return timezone;
    }

    public List<String> getTags() {
        return tags;
    }

    public NexusRecordStatus getStatus() {
        return status;
    }

    public void setStatus(NexusRecordStatus status) {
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

    public boolean canMoveTo(NexusRecordStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == NexusRecordStatus.ACTIVE;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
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

    public void moveTo(NexusRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "nexus record", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netLoad() {
        return Math.round(((double) version - (double) batchSize) * 100.0) / 100.0;
    }

    public NexusRecord copy() {
        return new NexusRecord(code, name, unit, active, batchSize, version, timezone, tags, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
