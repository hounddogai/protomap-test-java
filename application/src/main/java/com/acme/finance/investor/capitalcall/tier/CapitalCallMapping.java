package com.acme.finance.investor.capitalcall.tier;

import com.acme.finance.kit.text.Text;

/** One capital call mapping, with what the planners need to act on it. */
public final class CapitalCallMapping {
    private final String code;
    private String title;
    private double weight;
    private double discount;
    private final boolean archived;
    private int startsAt;
    private final boolean pinned;
    private double principal;
    private final int capacity;
    private CapitalCallMappingStatus status;

    public CapitalCallMapping(
            String code,
            String title,
            double weight,
            double discount,
            boolean archived,
            int startsAt,
            boolean pinned,
            double principal,
            int capacity,
            CapitalCallMappingStatus status) {
        this.code = code;
        this.title = title;
        this.weight = weight;
        this.discount = discount;
        this.archived = archived;
        this.startsAt = startsAt;
        this.pinned = pinned;
        this.principal = principal;
        this.capacity = capacity;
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

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public int getCapacity() {
        return capacity;
    }

    public CapitalCallMappingStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallMappingStatus status) {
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

    public boolean canMoveTo(CapitalCallMappingStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == CapitalCallMappingStatus.RUNNING || next == CapitalCallMappingStatus.DONE;
            }
            case RUNNING -> {
                return next == CapitalCallMappingStatus.DONE || next == CapitalCallMappingStatus.FAILED;
            }
            case DONE -> {
                return next == CapitalCallMappingStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(CapitalCallMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedVolume() {
        return Math.round((discount - weight) * 100.0) / 100.0;
    }

    public CapitalCallMapping copy() {
        return new CapitalCallMapping(
                code,
                title,
                weight,
                discount,
                archived,
                startsAt,
                pinned,
                principal,
                capacity,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
