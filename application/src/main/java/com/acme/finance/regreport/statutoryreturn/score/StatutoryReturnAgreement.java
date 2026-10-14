package com.acme.finance.regreport.statutoryreturn.score;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A statutory return agreement as the statutory return team keeps it. */
public final class StatutoryReturnAgreement {
    private String code;
    private String title;
    private String category;
    private final List<String> tags;
    private final double weight;
    private final String country;
    private final double discount;
    private final int attempts;
    private final String region;
    private final double minimum;
    private StatutoryReturnAgreementStatus status;

    public StatutoryReturnAgreement(
            String code,
            String title,
            String category,
            List<String> tags,
            double weight,
            String country,
            double discount,
            int attempts,
            String region,
            double minimum,
            StatutoryReturnAgreementStatus status) {
        this.code = code;
        this.title = title;
        this.category = category;
        this.tags = tags;
        this.weight = weight;
        this.country = country;
        this.discount = discount;
        this.attempts = attempts;
        this.region = region;
        this.minimum = minimum;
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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getWeight() {
        return weight;
    }

    public String getCountry() {
        return country;
    }

    public double getDiscount() {
        return discount;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getRegion() {
        return region;
    }

    public double getMinimum() {
        return minimum;
    }

    public StatutoryReturnAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnAgreementStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StatutoryReturnAgreementStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == StatutoryReturnAgreementStatus.ACTIVE || next == StatutoryReturnAgreementStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == StatutoryReturnAgreementStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StatutoryReturnAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "statutory return agreement", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedLoad() {
        return Math.round((double) attempts * minimum * 100.0) / 100.0;
    }

    public StatutoryReturnAgreement copy() {
        return new StatutoryReturnAgreement(
                code,
                title,
                category,
                tags,
                weight,
                country,
                discount,
                attempts,
                region,
                minimum,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
