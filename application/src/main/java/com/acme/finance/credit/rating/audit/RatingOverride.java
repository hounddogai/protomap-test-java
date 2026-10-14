package com.acme.finance.credit.rating.audit;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A rating override. Its code is unique within a tenant. */
public final class RatingOverride {
    private final String code;
    private final String name;
    private final String phone;
    private final boolean approved;
    private final String counterparty;
    private final int sequence;
    private final List<String> tags;
    private final double taxRate;
    private final int tenorDays;
    private final String locale;
    private RatingOverrideStatus status;

    public RatingOverride(
            String code,
            String name,
            String phone,
            boolean approved,
            String counterparty,
            int sequence,
            List<String> tags,
            double taxRate,
            int tenorDays,
            String locale,
            RatingOverrideStatus status) {
        this.code = code;
        this.name = name;
        this.phone = phone;
        this.approved = approved;
        this.counterparty = counterparty;
        this.sequence = sequence;
        this.tags = tags;
        this.taxRate = taxRate;
        this.tenorDays = tenorDays;
        this.locale = locale;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getSequence() {
        return sequence;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getLocale() {
        return locale;
    }

    public RatingOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(RatingOverrideStatus status) {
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

    public boolean canMoveTo(RatingOverrideStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == RatingOverrideStatus.PUBLISHED || next == RatingOverrideStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == RatingOverrideStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(RatingOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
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
        return Math.round((taxRate - (double) sequence) * 100.0) / 100.0;
    }

    public RatingOverride copy() {
        return new RatingOverride(
                code,
                name,
                phone,
                approved,
                counterparty,
                sequence,
                tags,
                taxRate,
                tenorDays,
                locale,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
