package com.acme.finance.credit.covenant.target;

import com.acme.finance.kit.text.Text;

/** A covenant variance as the covenant team keeps it. */
public final class CovenantVariance {
    private String code;
    private final String title;
    private String ownerId;
    private int updatedAt;
    private final double minimum;
    private final int priority;
    private String locale;
    private int sequence;
    private int version;
    private CovenantVarianceStatus status;

    public CovenantVariance(
            String code,
            String title,
            String ownerId,
            int updatedAt,
            double minimum,
            int priority,
            String locale,
            int sequence,
            int version,
            CovenantVarianceStatus status) {
        this.code = code;
        this.title = title;
        this.ownerId = ownerId;
        this.updatedAt = updatedAt;
        this.minimum = minimum;
        this.priority = priority;
        this.locale = locale;
        this.sequence = sequence;
        this.version = version;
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

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getPriority() {
        return priority;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public CovenantVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantVarianceStatus status) {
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

    public boolean canMoveTo(CovenantVarianceStatus next) {
        switch (status) {
            case IDLE -> {
                return next == CovenantVarianceStatus.READY;
            }
            case WARMING -> {
                return next == CovenantVarianceStatus.READY || next == CovenantVarianceStatus.DRAINING;
            }
            case READY -> {
                return next == CovenantVarianceStatus.DRAINING || next == CovenantVarianceStatus.STOPPED;
            }
            case DRAINING -> {
                return next == CovenantVarianceStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(CovenantVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double effectiveLoad() {
        return Math.round((double) priority * minimum * 100.0) / 100.0;
    }

    public CovenantVariance copy() {
        return new CovenantVariance(
                code,
                title,
                ownerId,
                updatedAt,
                minimum,
                priority,
                locale,
                sequence,
                version,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
