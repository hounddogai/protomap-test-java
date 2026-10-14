package com.acme.finance.leasing.paymentschedule.scheduleslot;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A regional payment schedule preference as the payment schedule team keeps it. */
public final class RegionalPaymentSchedulePreference {
    private final String code;
    private final String title;
    private String ledgerCode;
    private String locale;
    private final String reviewer;
    private final Map<String, String> attributes;
    private double score;
    private RegionalPaymentSchedulePreferenceStatus status;

    public RegionalPaymentSchedulePreference(
            String code,
            String title,
            String ledgerCode,
            String locale,
            String reviewer,
            Map<String, String> attributes,
            double score,
            RegionalPaymentSchedulePreferenceStatus status) {
        this.code = code;
        this.title = title;
        this.ledgerCode = ledgerCode;
        this.locale = locale;
        this.reviewer = reviewer;
        this.attributes = attributes;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getReviewer() {
        return reviewer;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public RegionalPaymentSchedulePreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalPaymentSchedulePreferenceStatus status) {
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

    public boolean canMoveTo(RegionalPaymentSchedulePreferenceStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(RegionalPaymentSchedulePreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional payment schedule preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double measuredValue() {
        return score;
    }

    public RegionalPaymentSchedulePreference copy() {
        return new RegionalPaymentSchedulePreference(
                code,
                title,
                ledgerCode,
                locale,
                reviewer,
                attributes,
                score,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
