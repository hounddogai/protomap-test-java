package com.acme.finance.fpna.planversion.request;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One plan version review, with what the planners need to act on it. */
public final class PlanVersionReview {
    private final String code;
    private String title;
    private int expiresAt;
    private final String channel;
    private double margin;
    private double score;
    private final List<String> tags;
    private int valueDate;
    private String fiscalPeriod;
    private final int endsAt;
    private final int tenorDays;
    private PlanVersionReviewStatus status;

    public PlanVersionReview(
            String code,
            String title,
            int expiresAt,
            String channel,
            double margin,
            double score,
            List<String> tags,
            int valueDate,
            String fiscalPeriod,
            int endsAt,
            int tenorDays,
            PlanVersionReviewStatus status) {
        this.code = code;
        this.title = title;
        this.expiresAt = expiresAt;
        this.channel = channel;
        this.margin = margin;
        this.score = score;
        this.tags = tags;
        this.valueDate = valueDate;
        this.fiscalPeriod = fiscalPeriod;
        this.endsAt = endsAt;
        this.tenorDays = tenorDays;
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

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getChannel() {
        return channel;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public PlanVersionReviewStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionReviewStatus status) {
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

    public boolean canMoveTo(PlanVersionReviewStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == PlanVersionReviewStatus.REOPENED || next == PlanVersionReviewStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PlanVersionReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedValue() {
        return Math.round(((double) endsAt + margin) * 100.0) / 100.0;
    }

    public PlanVersionReview copy() {
        return new PlanVersionReview(
                code,
                title,
                expiresAt,
                channel,
                margin,
                score,
                tags,
                valueDate,
                fiscalPeriod,
                endsAt,
                tenorDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
