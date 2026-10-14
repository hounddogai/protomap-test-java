package com.acme.finance.credit.creditline.segment;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A regional credit line slot as the credit line team keeps it. */
public final class RegionalCreditLineSlot {
    private final String code;
    private String label;
    private final double principal;
    private int priority;
    private final String contactEmail;
    private String fiscalPeriod;
    private final int valueDate;
    private final int tenorDays;
    private int expiresAt;
    private final List<String> tags;
    private RegionalCreditLineSlotStatus status;

    public RegionalCreditLineSlot(
            String code,
            String label,
            double principal,
            int priority,
            String contactEmail,
            String fiscalPeriod,
            int valueDate,
            int tenorDays,
            int expiresAt,
            List<String> tags,
            RegionalCreditLineSlotStatus status) {
        this.code = code;
        this.label = label;
        this.principal = principal;
        this.priority = priority;
        this.contactEmail = contactEmail;
        this.fiscalPeriod = fiscalPeriod;
        this.valueDate = valueDate;
        this.tenorDays = tenorDays;
        this.expiresAt = expiresAt;
        this.tags = tags;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public List<String> getTags() {
        return tags;
    }

    public RegionalCreditLineSlotStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalCreditLineSlotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RegionalCreditLineSlotStatus next) {
        switch (status) {
            case NEW -> {
                return next == RegionalCreditLineSlotStatus.DONE;
            }
            case QUEUED -> {
                return next == RegionalCreditLineSlotStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RegionalCreditLineSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional credit line slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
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
        return Math.round(((double) valueDate + (double) tenorDays) * 100.0) / 100.0;
    }

    public RegionalCreditLineSlot copy() {
        return new RegionalCreditLineSlot(
                code,
                label,
                principal,
                priority,
                contactEmail,
                fiscalPeriod,
                valueDate,
                tenorDays,
                expiresAt,
                tags,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
