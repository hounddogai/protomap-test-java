package com.acme.finance.taxops.filing.filingmanifest;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A global filing batch. Its code is unique within a tenant. */
public final class GlobalFilingBatch {
    private final String code;
    private String name;
    private int createdAt;
    private final int graceDays;
    private final String source;
    private final int sequence;
    private final String costCenter;
    private final List<String> tags;
    private final int expiresAt;
    private final boolean archived;
    private final String checksum;
    private GlobalFilingBatchStatus status;

    public GlobalFilingBatch(
            String code,
            String name,
            int createdAt,
            int graceDays,
            String source,
            int sequence,
            String costCenter,
            List<String> tags,
            int expiresAt,
            boolean archived,
            String checksum,
            GlobalFilingBatchStatus status) {
        this.code = code;
        this.name = name;
        this.createdAt = createdAt;
        this.graceDays = graceDays;
        this.source = source;
        this.sequence = sequence;
        this.costCenter = costCenter;
        this.tags = tags;
        this.expiresAt = expiresAt;
        this.archived = archived;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getSource() {
        return source;
    }

    public int getSequence() {
        return sequence;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getChecksum() {
        return checksum;
    }

    public GlobalFilingBatchStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalFilingBatchStatus status) {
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

    public boolean canMoveTo(GlobalFilingBatchStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED -> {
                        return true;
                    }
                }
                return false;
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
                return next == GlobalFilingBatchStatus.COMPLETED || next == GlobalFilingBatchStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == GlobalFilingBatchStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(GlobalFilingBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global filing batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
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
        return Math.round((double) sequence * (double) expiresAt * 100.0) / 100.0;
    }

    public GlobalFilingBatch copy() {
        return new GlobalFilingBatch(
                code,
                name,
                createdAt,
                graceDays,
                source,
                sequence,
                costCenter,
                tags,
                expiresAt,
                archived,
                checksum,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
