package com.acme.finance.revrec.schedule.segment;

import com.acme.finance.kit.text.Text;

/** One legacy schedule target, with what the planners need to act on it. */
public final class LegacyScheduleTarget {
    private final String code;
    private String name;
    private String description;
    private final double minimum;
    private String phone;
    private final double rate;
    private double amount;
    private final String segment;
    private final double score;
    private final double weight;
    private LegacyScheduleTargetStatus status;

    public LegacyScheduleTarget(
            String code,
            String name,
            String description,
            double minimum,
            String phone,
            double rate,
            double amount,
            String segment,
            double score,
            double weight,
            LegacyScheduleTargetStatus status) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.minimum = minimum;
        this.phone = phone;
        this.rate = rate;
        this.amount = amount;
        this.segment = segment;
        this.score = score;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public double getRate() {
        return rate;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getSegment() {
        return segment;
    }

    public double getScore() {
        return score;
    }

    public double getWeight() {
        return weight;
    }

    public LegacyScheduleTargetStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyScheduleTargetStatus status) {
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

    public boolean canMoveTo(LegacyScheduleTargetStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(LegacyScheduleTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy schedule target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedExposure() {
        return Math.round((score + minimum) * 100.0) / 100.0;
    }

    public LegacyScheduleTarget copy() {
        return new LegacyScheduleTarget(
                code,
                name,
                description,
                minimum,
                phone,
                rate,
                amount,
                segment,
                score,
                weight,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
