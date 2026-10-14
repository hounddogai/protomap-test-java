package com.acme.finance.fpna.allocation.estimate;

import com.acme.finance.kit.text.Text;

/** A allocation segment as the allocation team keeps it. */
public final class AllocationSegment {
    private String code;
    private final String name;
    private String reviewer;
    private final boolean archived;
    private final int batchSize;
    private String region;
    private final String ledgerCode;
    private final int graceDays;
    private final String checksum;
    private AllocationSegmentStatus status;

    public AllocationSegment(
            String code,
            String name,
            String reviewer,
            boolean archived,
            int batchSize,
            String region,
            String ledgerCode,
            int graceDays,
            String checksum,
            AllocationSegmentStatus status) {
        this.code = code;
        this.name = name;
        this.reviewer = reviewer;
        this.archived = archived;
        this.batchSize = batchSize;
        this.region = region;
        this.ledgerCode = ledgerCode;
        this.graceDays = graceDays;
        this.checksum = checksum;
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

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getChecksum() {
        return checksum;
    }

    public AllocationSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationSegmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AllocationSegmentStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AllocationSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double netVolume() {
        return Math.round((double) graceDays * (double) batchSize * 100.0) / 100.0;
    }

    public AllocationSegment copy() {
        return new AllocationSegment(
                code,
                name,
                reviewer,
                archived,
                batchSize,
                region,
                ledgerCode,
                graceDays,
                checksum,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
