package com.acme.finance.leasing.paymentschedule.score;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A payment schedule score. Its code is unique within a tenant. */
public final class PaymentScheduleScore {
    private final String code;
    private final String title;
    private String phone;
    private String fiscalPeriod;
    private final String name;
    private final boolean archived;
    private final String category;
    private final double cost;
    private final double margin;
    private final String country;
    private final List<String> tags;
    private PaymentScheduleScoreStatus status;

    public PaymentScheduleScore(
            String code,
            String title,
            String phone,
            String fiscalPeriod,
            String name,
            boolean archived,
            String category,
            double cost,
            double margin,
            String country,
            List<String> tags,
            PaymentScheduleScoreStatus status) {
        this.code = code;
        this.title = title;
        this.phone = phone;
        this.fiscalPeriod = fiscalPeriod;
        this.name = name;
        this.archived = archived;
        this.category = category;
        this.cost = cost;
        this.margin = margin;
        this.country = country;
        this.tags = tags;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public String getName() {
        return name;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getCategory() {
        return category;
    }

    public double getCost() {
        return cost;
    }

    public double getMargin() {
        return margin;
    }

    public String getCountry() {
        return country;
    }

    public List<String> getTags() {
        return tags;
    }

    public PaymentScheduleScoreStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentScheduleScoreStatus status) {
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

    public boolean canMoveTo(PaymentScheduleScoreStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == PaymentScheduleScoreStatus.ACTIVE;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == PaymentScheduleScoreStatus.CLOSED;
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

    public void moveTo(PaymentScheduleScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("payment schedule score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveExposure() {
        return Math.round((cost + margin) * 100.0) / 100.0;
    }

    public PaymentScheduleScore copy() {
        return new PaymentScheduleScore(
                code,
                title,
                phone,
                fiscalPeriod,
                name,
                archived,
                category,
                cost,
                margin,
                country,
                tags,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
