package com.acme.finance.credit.limitbreach.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a limit breach profile and its current status. */
public final class LimitBreachProfile {
    private final String code;
    private final String name;
    private int endsAt;
    private final double fxRate;
    private final int valueDate;
    private String notes;
    private final List<String> tags;
    private final String currency;
    private final String summary;
    private final String reviewer;
    private LimitBreachProfileStatus status;

    public LimitBreachProfile(
            String code,
            String name,
            int endsAt,
            double fxRate,
            int valueDate,
            String notes,
            List<String> tags,
            String currency,
            String summary,
            String reviewer,
            LimitBreachProfileStatus status) {
        this.code = code;
        this.name = name;
        this.endsAt = endsAt;
        this.fxRate = fxRate;
        this.valueDate = valueDate;
        this.notes = notes;
        this.tags = tags;
        this.currency = currency;
        this.summary = summary;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getCurrency() {
        return currency;
    }

    public String getSummary() {
        return summary;
    }

    public String getReviewer() {
        return reviewer;
    }

    public LimitBreachProfileStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachProfileStatus status) {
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

    public boolean canMoveTo(LimitBreachProfileStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LimitBreachProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "limit breach profile", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveVolume() {
        return Math.round(((double) valueDate + (double) endsAt) * 100.0) / 100.0;
    }

    public LimitBreachProfile copy() {
        return new LimitBreachProfile(
                code,
                name,
                endsAt,
                fxRate,
                valueDate,
                notes,
                tags,
                currency,
                summary,
                reviewer,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
