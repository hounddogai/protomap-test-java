package com.acme.finance.fpna.allocation.notice;

import com.acme.finance.kit.text.Text;

/** A allocation notice. Its code is unique within a tenant. */
public final class AllocationNotice {
    private final String code;
    private String title;
    private final double score;
    private String counterparty;
    private String segment;
    private final int retries;
    private AllocationNoticeStatus status;

    public AllocationNotice(
            String code,
            String title,
            double score,
            String counterparty,
            String segment,
            int retries,
            AllocationNoticeStatus status) {
        this.code = code;
        this.title = title;
        this.score = score;
        this.counterparty = counterparty;
        this.segment = segment;
        this.retries = retries;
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

    public double getScore() {
        return score;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public int getRetries() {
        return retries;
    }

    public AllocationNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationNoticeStatus status) {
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

    public boolean canMoveTo(AllocationNoticeStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == AllocationNoticeStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(AllocationNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netVolume() {
        return Math.round((score + (double) retries) * 100.0) / 100.0;
    }

    public AllocationNotice copy() {
        return new AllocationNotice(code, title, score, counterparty, segment, retries, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
