package com.acme.finance.regreport.validation.score;

import com.acme.finance.kit.text.Text;

/** One strict validation score, with what the planners need to act on it. */
public final class StrictValidationScore {
    private String code;
    private String title;
    private final String category;
    private String country;
    private final boolean active;
    private final String region;
    private final double score;
    private StrictValidationScoreStatus status;

    public StrictValidationScore(
            String code,
            String title,
            String category,
            String country,
            boolean active,
            String region,
            double score,
            StrictValidationScoreStatus status) {
        this.code = code;
        this.title = title;
        this.category = category;
        this.country = country;
        this.active = active;
        this.region = region;
        this.score = score;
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

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public boolean isActive() {
        return active;
    }

    public String getRegion() {
        return region;
    }

    public double getScore() {
        return score;
    }

    public StrictValidationScoreStatus getStatus() {
        return status;
    }

    public void setStatus(StrictValidationScoreStatus status) {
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

    public boolean canMoveTo(StrictValidationScoreStatus next) {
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
                return next == StrictValidationScoreStatus.PUBLISHED || next == StrictValidationScoreStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == StrictValidationScoreStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(StrictValidationScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict validation score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double measuredValue() {
        return score;
    }

    public StrictValidationScore copy() {
        return new StrictValidationScore(code, title, category, country, active, region, score, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
