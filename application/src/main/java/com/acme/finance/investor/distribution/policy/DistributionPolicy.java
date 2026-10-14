package com.acme.finance.investor.distribution.policy;

import com.acme.finance.kit.text.Text;

/** One distribution policy, with what the planners need to act on it. */
public final class DistributionPolicy {
    private final String code;
    private final String name;
    private final String source;
    private final int durationMinutes;
    private final boolean archived;
    private final String phone;
    private final double ceiling;
    private final boolean pinned;
    private DistributionPolicyStatus status;

    public DistributionPolicy(
            String code,
            String name,
            String source,
            int durationMinutes,
            boolean archived,
            String phone,
            double ceiling,
            boolean pinned,
            DistributionPolicyStatus status) {
        this.code = code;
        this.name = name;
        this.source = source;
        this.durationMinutes = durationMinutes;
        this.archived = archived;
        this.phone = phone;
        this.ceiling = ceiling;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getSource() {
        return source;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getPhone() {
        return phone;
    }

    public double getCeiling() {
        return ceiling;
    }

    public boolean isPinned() {
        return pinned;
    }

    public DistributionPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionPolicyStatus status) {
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

    public boolean canMoveTo(DistributionPolicyStatus next) {
        switch (status) {
            case CREATED -> {
                return next == DistributionPolicyStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == DistributionPolicyStatus.PUBLISHED || next == DistributionPolicyStatus.RETIRED;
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

    public void moveTo(DistributionPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netTotal() {
        return Math.round((double) durationMinutes * ceiling * 100.0) / 100.0;
    }

    public DistributionPolicy copy() {
        return new DistributionPolicy(code, name, source, durationMinutes, archived, phone, ceiling, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
