package com.acme.finance.cashmgmt.liquidity.allocation;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A liquidity reservation. Its code is unique within a tenant. */
public final class LiquidityReservation {
    private final String code;
    private String title;
    private final String ownerId;
    private final double budget;
    private final double score;
    private final boolean archived;
    private final Map<String, String> attributes;
    private final String externalRef;
    private final int durationMinutes;
    private final double cost;
    private LiquidityReservationStatus status;

    public LiquidityReservation(
            String code,
            String title,
            String ownerId,
            double budget,
            double score,
            boolean archived,
            Map<String, String> attributes,
            String externalRef,
            int durationMinutes,
            double cost,
            LiquidityReservationStatus status) {
        this.code = code;
        this.title = title;
        this.ownerId = ownerId;
        this.budget = budget;
        this.score = score;
        this.archived = archived;
        this.attributes = attributes;
        this.externalRef = externalRef;
        this.durationMinutes = durationMinutes;
        this.cost = cost;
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

    public String getOwnerId() {
        return ownerId;
    }

    public double getBudget() {
        return budget;
    }

    public double getScore() {
        return score;
    }

    public boolean isArchived() {
        return archived;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getCost() {
        return cost;
    }

    public LiquidityReservationStatus getStatus() {
        return status;
    }

    public void setStatus(LiquidityReservationStatus status) {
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

    public boolean canMoveTo(LiquidityReservationStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == LiquidityReservationStatus.REVOKED || next == LiquidityReservationStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == LiquidityReservationStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == LiquidityReservationStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(LiquidityReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "liquidity reservation", code);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double adjustedVolume() {
        return Math.round(score * (double) durationMinutes * 100.0) / 100.0;
    }

    public LiquidityReservation copy() {
        return new LiquidityReservation(
                code,
                title,
                ownerId,
                budget,
                score,
                archived,
                attributes,
                externalRef,
                durationMinutes,
                cost,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
