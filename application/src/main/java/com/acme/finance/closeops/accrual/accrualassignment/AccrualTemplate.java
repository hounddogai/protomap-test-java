package com.acme.finance.closeops.accrual.accrualassignment;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A accrual template as the accrual team keeps it. */
public final class AccrualTemplate {
    private String code;
    private String name;
    private final int valueDate;
    private int startsAt;
    private final int graceDays;
    private final String ownerId;
    private final String contactEmail;
    private final List<String> tags;
    private final String counterparty;
    private AccrualTemplateStatus status;

    public AccrualTemplate(
            String code,
            String name,
            int valueDate,
            int startsAt,
            int graceDays,
            String ownerId,
            String contactEmail,
            List<String> tags,
            String counterparty,
            AccrualTemplateStatus status) {
        this.code = code;
        this.name = name;
        this.valueDate = valueDate;
        this.startsAt = startsAt;
        this.graceDays = graceDays;
        this.ownerId = ownerId;
        this.contactEmail = contactEmail;
        this.tags = tags;
        this.counterparty = counterparty;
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

    public int getValueDate() {
        return valueDate;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public AccrualTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualTemplateStatus status) {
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

    public boolean canMoveTo(AccrualTemplateStatus next) {
        switch (status) {
            case CREATED -> {
                return next == AccrualTemplateStatus.VALIDATED || next == AccrualTemplateStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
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

    public void moveTo(AccrualTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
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
        return Math.round(((double) startsAt + (double) valueDate) * 100.0) / 100.0;
    }

    public AccrualTemplate copy() {
        return new AccrualTemplate(
                code,
                name,
                valueDate,
                startsAt,
                graceDays,
                ownerId,
                contactEmail,
                tags,
                counterparty,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
