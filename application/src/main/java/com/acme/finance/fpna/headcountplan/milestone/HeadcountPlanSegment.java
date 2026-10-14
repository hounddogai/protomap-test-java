package com.acme.finance.fpna.headcountplan.milestone;

import com.acme.finance.kit.text.Text;

/** A headcount plan segment. Its code is unique within a tenant. */
public final class HeadcountPlanSegment {
    private final String code;
    private final String name;
    private String ownerId;
    private final double score;
    private final int windowDays;
    private final double principal;
    private String entityCode;
    private final double weight;
    private HeadcountPlanSegmentStatus status;

    public HeadcountPlanSegment(
            String code,
            String name,
            String ownerId,
            double score,
            int windowDays,
            double principal,
            String entityCode,
            double weight,
            HeadcountPlanSegmentStatus status) {
        this.code = code;
        this.name = name;
        this.ownerId = ownerId;
        this.score = score;
        this.windowDays = windowDays;
        this.principal = principal;
        this.entityCode = entityCode;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public double getScore() {
        return score;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public double getWeight() {
        return weight;
    }

    public HeadcountPlanSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanSegmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(HeadcountPlanSegmentStatus next) {
        switch (status) {
            case IDLE -> {
                return next == HeadcountPlanSegmentStatus.WARMING || next == HeadcountPlanSegmentStatus.DRAINING;
            }
            case WARMING -> {
                return next == HeadcountPlanSegmentStatus.DRAINING;
            }
            case READY -> {
                return next == HeadcountPlanSegmentStatus.DRAINING || next == HeadcountPlanSegmentStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(HeadcountPlanSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double weightedValue() {
        return Math.round(score * (double) windowDays * 100.0) / 100.0;
    }

    public HeadcountPlanSegment copy() {
        return new HeadcountPlanSegment(code, name, ownerId, score, windowDays, principal, entityCode, weight, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
