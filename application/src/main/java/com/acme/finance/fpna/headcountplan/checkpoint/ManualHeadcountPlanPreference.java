package com.acme.finance.fpna.headcountplan.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A manual headcount plan preference. Its code is unique within a tenant. */
public final class ManualHeadcountPlanPreference {
    private String code;
    private String title;
    private final boolean visible;
    private String contactEmail;
    private final Map<String, String> attributes;
    private int updatedAt;
    private final String ledgerCode;
    private final String fiscalPeriod;
    private ManualHeadcountPlanPreferenceStatus status;

    public ManualHeadcountPlanPreference(
            String code,
            String title,
            boolean visible,
            String contactEmail,
            Map<String, String> attributes,
            int updatedAt,
            String ledgerCode,
            String fiscalPeriod,
            ManualHeadcountPlanPreferenceStatus status) {
        this.code = code;
        this.title = title;
        this.visible = visible;
        this.contactEmail = contactEmail;
        this.attributes = attributes;
        this.updatedAt = updatedAt;
        this.ledgerCode = ledgerCode;
        this.fiscalPeriod = fiscalPeriod;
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

    public boolean isVisible() {
        return visible;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public ManualHeadcountPlanPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(ManualHeadcountPlanPreferenceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ManualHeadcountPlanPreferenceStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == ManualHeadcountPlanPreferenceStatus.DRAINING || next == ManualHeadcountPlanPreferenceStatus.STOPPED;
            }
            case READY -> {
                return next == ManualHeadcountPlanPreferenceStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ManualHeadcountPlanPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual headcount plan preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "manual headcount plan preference", code);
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
        return (double) updatedAt;
    }

    public ManualHeadcountPlanPreference copy() {
        return new ManualHeadcountPlanPreference(
                code,
                title,
                visible,
                contactEmail,
                attributes,
                updatedAt,
                ledgerCode,
                fiscalPeriod,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
