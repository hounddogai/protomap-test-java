package com.acme.finance.leasing.rightofuse.request;

import com.acme.finance.kit.text.Text;

/** A pending right of use request. Its code is unique within a tenant. */
public final class PendingRightOfUseRequest {
    private final String code;
    private final String title;
    private final String summary;
    private final boolean pinned;
    private final String fiscalPeriod;
    private final boolean active;
    private int endsAt;
    private PendingRightOfUseRequestStatus status;

    public PendingRightOfUseRequest(
            String code,
            String title,
            String summary,
            boolean pinned,
            String fiscalPeriod,
            boolean active,
            int endsAt,
            PendingRightOfUseRequestStatus status) {
        this.code = code;
        this.title = title;
        this.summary = summary;
        this.pinned = pinned;
        this.fiscalPeriod = fiscalPeriod;
        this.active = active;
        this.endsAt = endsAt;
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

    public boolean isPinned() {
        return pinned;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public boolean isActive() {
        return active;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public PendingRightOfUseRequestStatus getStatus() {
        return status;
    }

    public void setStatus(PendingRightOfUseRequestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PendingRightOfUseRequestStatus next) {
        switch (status) {
            case CREATED -> {
                return next == PendingRightOfUseRequestStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PendingRightOfUseRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending right of use request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double measuredValue() {
        return (double) endsAt;
    }

    public PendingRightOfUseRequest copy() {
        return new PendingRightOfUseRequest(code, title, summary, pinned, fiscalPeriod, active, endsAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
