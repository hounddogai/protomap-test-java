package com.acme.finance.regreport.filing.quota;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A filing tier as the filing team keeps it. */
public final class FilingTier {
    private String code;
    private String name;
    private int endsAt;
    private final int valueDate;
    private final boolean archived;
    private final int capacity;
    private double score;
    private final double discount;
    private final List<String> tags;
    private final double amount;
    private final double interestRate;
    private FilingTierStatus status;

    public FilingTier(
            String code,
            String name,
            int endsAt,
            int valueDate,
            boolean archived,
            int capacity,
            double score,
            double discount,
            List<String> tags,
            double amount,
            double interestRate,
            FilingTierStatus status) {
        this.code = code;
        this.name = name;
        this.endsAt = endsAt;
        this.valueDate = valueDate;
        this.archived = archived;
        this.capacity = capacity;
        this.score = score;
        this.discount = discount;
        this.tags = tags;
        this.amount = amount;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getValueDate() {
        return valueDate;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public double getDiscount() {
        return discount;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getAmount() {
        return amount;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public FilingTierStatus getStatus() {
        return status;
    }

    public void setStatus(FilingTierStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FilingTierStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == FilingTierStatus.APPROVED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FilingTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedVolume() {
        return Math.round((double) endsAt * (double) valueDate * 100.0) / 100.0;
    }

    public FilingTier copy() {
        return new FilingTier(
                code,
                name,
                endsAt,
                valueDate,
                archived,
                capacity,
                score,
                discount,
                tags,
                amount,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
