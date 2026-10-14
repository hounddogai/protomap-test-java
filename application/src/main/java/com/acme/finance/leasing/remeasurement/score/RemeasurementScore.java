package com.acme.finance.leasing.remeasurement.score;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A remeasurement score. Its code is unique within a tenant. */
public final class RemeasurementScore {
    private final String code;
    private final String name;
    private final boolean active;
    private int version;
    private final List<String> tags;
    private final String segment;
    private final double cost;
    private final String fiscalPeriod;
    private final double score;
    private int startsAt;
    private final String country;
    private RemeasurementScoreStatus status;

    public RemeasurementScore(
            String code,
            String name,
            boolean active,
            int version,
            List<String> tags,
            String segment,
            double cost,
            String fiscalPeriod,
            double score,
            int startsAt,
            String country,
            RemeasurementScoreStatus status) {
        this.code = code;
        this.name = name;
        this.active = active;
        this.version = version;
        this.tags = tags;
        this.segment = segment;
        this.cost = cost;
        this.fiscalPeriod = fiscalPeriod;
        this.score = score;
        this.startsAt = startsAt;
        this.country = country;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isActive() {
        return active;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getSegment() {
        return segment;
    }

    public double getCost() {
        return cost;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getScore() {
        return score;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getCountry() {
        return country;
    }

    public RemeasurementScoreStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementScoreStatus status) {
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

    public boolean canMoveTo(RemeasurementScoreStatus next) {
        switch (status) {
            case IDLE -> {
                return next == RemeasurementScoreStatus.WARMING || next == RemeasurementScoreStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(RemeasurementScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netExposure() {
        return Math.round((score - (double) version) * 100.0) / 100.0;
    }

    public RemeasurementScore copy() {
        return new RemeasurementScore(
                code,
                name,
                active,
                version,
                tags,
                segment,
                cost,
                fiscalPeriod,
                score,
                startsAt,
                country,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
