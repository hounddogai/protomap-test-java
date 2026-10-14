package com.acme.finance.regreport.attestation.group;

import com.acme.finance.kit.text.Text;

/** One strict attestation notice, with what the planners need to act on it. */
public final class StrictAttestationNotice {
    private String code;
    private String name;
    private final int capacity;
    private final double approvalLimit;
    private final double threshold;
    private String notes;
    private int startsAt;
    private final boolean visible;
    private StrictAttestationNoticeStatus status;

    public StrictAttestationNotice(
            String code,
            String name,
            int capacity,
            double approvalLimit,
            double threshold,
            String notes,
            int startsAt,
            boolean visible,
            StrictAttestationNoticeStatus status) {
        this.code = code;
        this.name = name;
        this.capacity = capacity;
        this.approvalLimit = approvalLimit;
        this.threshold = threshold;
        this.notes = notes;
        this.startsAt = startsAt;
        this.visible = visible;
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

    public void setName(String name) {
        this.name = name;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public boolean isVisible() {
        return visible;
    }

    public StrictAttestationNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(StrictAttestationNoticeStatus status) {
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

    public boolean canMoveTo(StrictAttestationNoticeStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == StrictAttestationNoticeStatus.PUBLISHED;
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

    public void moveTo(StrictAttestationNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict attestation notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "strict attestation notice", code);
    }

    public double netVolume() {
        return Math.round((approvalLimit + (double) capacity) * 100.0) / 100.0;
    }

    public StrictAttestationNotice copy() {
        return new StrictAttestationNotice(
                code,
                name,
                capacity,
                approvalLimit,
                threshold,
                notes,
                startsAt,
                visible,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
