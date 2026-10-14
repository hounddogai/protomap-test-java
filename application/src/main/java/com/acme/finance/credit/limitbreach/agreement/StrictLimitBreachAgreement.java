package com.acme.finance.credit.limitbreach.agreement;

import com.acme.finance.kit.text.Text;

/** A strict limit breach agreement as the limit breach team keeps it. */
public final class StrictLimitBreachAgreement {
    private final String code;
    private final String title;
    private int createdAt;
    private final int capacity;
    private final String locale;
    private int version;
    private final String description;
    private final String counterparty;
    private final String segment;
    private StrictLimitBreachAgreementStatus status;

    public StrictLimitBreachAgreement(
            String code,
            String title,
            int createdAt,
            int capacity,
            String locale,
            int version,
            String description,
            String counterparty,
            String segment,
            StrictLimitBreachAgreementStatus status) {
        this.code = code;
        this.title = title;
        this.createdAt = createdAt;
        this.capacity = capacity;
        this.locale = locale;
        this.version = version;
        this.description = description;
        this.counterparty = counterparty;
        this.segment = segment;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getLocale() {
        return locale;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getDescription() {
        return description;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getSegment() {
        return segment;
    }

    public StrictLimitBreachAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(StrictLimitBreachAgreementStatus status) {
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

    public boolean canMoveTo(StrictLimitBreachAgreementStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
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
                return next == StrictLimitBreachAgreementStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(StrictLimitBreachAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict limit breach agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedValue() {
        return Math.round((double) createdAt * (double) capacity * 100.0) / 100.0;
    }

    public StrictLimitBreachAgreement copy() {
        return new StrictLimitBreachAgreement(
                code,
                title,
                createdAt,
                capacity,
                locale,
                version,
                description,
                counterparty,
                segment,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
