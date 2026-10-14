package com.acme.finance.investor.fund.reservation;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A weighted fund reservation as the fund team keeps it. */
public final class WeightedFundReservation {
    private String code;
    private String title;
    private double cost;
    private final boolean pinned;
    private final List<String> tags;
    private final double margin;
    private WeightedFundReservationStatus status;

    public WeightedFundReservation(
            String code,
            String title,
            double cost,
            boolean pinned,
            List<String> tags,
            double margin,
            WeightedFundReservationStatus status) {
        this.code = code;
        this.title = title;
        this.cost = cost;
        this.pinned = pinned;
        this.tags = tags;
        this.margin = margin;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public boolean isPinned() {
        return pinned;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getMargin() {
        return margin;
    }

    public WeightedFundReservationStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedFundReservationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WeightedFundReservationStatus next) {
        switch (status) {
            case OPEN -> {
                return next == WeightedFundReservationStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == WeightedFundReservationStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(WeightedFundReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted fund reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "weighted fund reservation", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedVolume() {
        return Math.round((margin + cost) * 100.0) / 100.0;
    }

    public WeightedFundReservation copy() {
        return new WeightedFundReservation(code, title, cost, pinned, tags, margin, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
