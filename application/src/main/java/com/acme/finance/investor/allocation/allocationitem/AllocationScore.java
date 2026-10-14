package com.acme.finance.investor.allocation.allocationitem;

import com.acme.finance.kit.text.Text;

/** A allocation score. Its code is unique within a tenant. */
public final class AllocationScore {
    private String code;
    private String title;
    private int endsAt;
    private final String region;
    private String segment;
    private AllocationScoreStatus status;

    public AllocationScore(
            String code,
            String title,
            int endsAt,
            String region,
            String segment,
            AllocationScoreStatus status) {
        this.code = code;
        this.title = title;
        this.endsAt = endsAt;
        this.region = region;
        this.segment = segment;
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

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getRegion() {
        return region;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public AllocationScoreStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationScoreStatus status) {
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

    public boolean canMoveTo(AllocationScoreStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == AllocationScoreStatus.REVOKED || next == AllocationScoreStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == AllocationScoreStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(AllocationScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double measuredValue() {
        return (double) endsAt;
    }

    public AllocationScore copy() {
        return new AllocationScore(code, title, endsAt, region, segment, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
