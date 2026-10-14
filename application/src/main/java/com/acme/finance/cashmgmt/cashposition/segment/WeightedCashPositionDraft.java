package com.acme.finance.cashmgmt.cashposition.segment;

import com.acme.finance.kit.text.Text;

/** The record of a weighted cash position draft and its current status. */
public final class WeightedCashPositionDraft {
    private final String code;
    private final String name;
    private final int sequence;
    private int startsAt;
    private final boolean archived;
    private final int graceDays;
    private final String reviewer;
    private final double cost;
    private final String contactEmail;
    private WeightedCashPositionDraftStatus status;

    public WeightedCashPositionDraft(
            String code,
            String name,
            int sequence,
            int startsAt,
            boolean archived,
            int graceDays,
            String reviewer,
            double cost,
            String contactEmail,
            WeightedCashPositionDraftStatus status) {
        this.code = code;
        this.name = name;
        this.sequence = sequence;
        this.startsAt = startsAt;
        this.archived = archived;
        this.graceDays = graceDays;
        this.reviewer = reviewer;
        this.cost = cost;
        this.contactEmail = contactEmail;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getSequence() {
        return sequence;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getCost() {
        return cost;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public WeightedCashPositionDraftStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedCashPositionDraftStatus status) {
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

    public boolean canMoveTo(WeightedCashPositionDraftStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == WeightedCashPositionDraftStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(WeightedCashPositionDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted cash position draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double adjustedVolume() {
        return Math.round(((double) graceDays - cost) * 100.0) / 100.0;
    }

    public WeightedCashPositionDraft copy() {
        return new WeightedCashPositionDraft(
                code,
                name,
                sequence,
                startsAt,
                archived,
                graceDays,
                reviewer,
                cost,
                contactEmail,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
