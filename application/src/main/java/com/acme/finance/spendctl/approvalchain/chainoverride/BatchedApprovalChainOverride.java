package com.acme.finance.spendctl.approvalchain.chainoverride;

import com.acme.finance.kit.text.Text;

/** One batched approval chain override, with what the planners need to act on it. */
public final class BatchedApprovalChainOverride {
    private String code;
    private final String title;
    private int capacity;
    private int windowDays;
    private final double principal;
    private final String country;
    private int startsAt;
    private BatchedApprovalChainOverrideStatus status;

    public BatchedApprovalChainOverride(
            String code,
            String title,
            int capacity,
            int windowDays,
            double principal,
            String country,
            int startsAt,
            BatchedApprovalChainOverrideStatus status) {
        this.code = code;
        this.title = title;
        this.capacity = capacity;
        this.windowDays = windowDays;
        this.principal = principal;
        this.country = country;
        this.startsAt = startsAt;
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

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getCountry() {
        return country;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public BatchedApprovalChainOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedApprovalChainOverrideStatus status) {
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

    public boolean canMoveTo(BatchedApprovalChainOverrideStatus next) {
        switch (status) {
            case CREATED -> {
                return next == BatchedApprovalChainOverrideStatus.PUBLISHED;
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

    public void moveTo(BatchedApprovalChainOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched approval chain override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "batched approval chain override", code);
    }

    public double netValue() {
        return Math.round((principal + (double) capacity) * 100.0) / 100.0;
    }

    public BatchedApprovalChainOverride copy() {
        return new BatchedApprovalChainOverride(
                code,
                title,
                capacity,
                windowDays,
                principal,
                country,
                startsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
