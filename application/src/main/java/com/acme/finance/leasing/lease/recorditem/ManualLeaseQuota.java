package com.acme.finance.leasing.lease.recorditem;

import com.acme.finance.kit.text.Text;

/** A manual lease quota as the lease team keeps it. */
public final class ManualLeaseQuota {
    private String code;
    private final String title;
    private final int graceDays;
    private String category;
    private int sequence;
    private final boolean visible;
    private int createdAt;
    private final double cost;
    private final int durationMinutes;
    private final double principal;
    private final String country;
    private ManualLeaseQuotaStatus status;

    public ManualLeaseQuota(
            String code,
            String title,
            int graceDays,
            String category,
            int sequence,
            boolean visible,
            int createdAt,
            double cost,
            int durationMinutes,
            double principal,
            String country,
            ManualLeaseQuotaStatus status) {
        this.code = code;
        this.title = title;
        this.graceDays = graceDays;
        this.category = category;
        this.sequence = sequence;
        this.visible = visible;
        this.createdAt = createdAt;
        this.cost = cost;
        this.durationMinutes = durationMinutes;
        this.principal = principal;
        this.country = country;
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

    public int getGraceDays() {
        return graceDays;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getCost() {
        return cost;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getCountry() {
        return country;
    }

    public ManualLeaseQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(ManualLeaseQuotaStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ManualLeaseQuotaStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == ManualLeaseQuotaStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ManualLeaseQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual lease quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "manual lease quota", code);
    }

    public double weightedVolume() {
        return Math.round((double) sequence * (double) graceDays * 100.0) / 100.0;
    }

    public ManualLeaseQuota copy() {
        return new ManualLeaseQuota(
                code,
                title,
                graceDays,
                category,
                sequence,
                visible,
                createdAt,
                cost,
                durationMinutes,
                principal,
                country,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
