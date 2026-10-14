package com.acme.finance.credit.creditline.score;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A credit line tier. Its code is unique within a tenant. */
public final class CreditLineTier {
    private String code;
    private String label;
    private final double budget;
    private final boolean archived;
    private int graceDays;
    private final int capacity;
    private final String glAccount;
    private String notes;
    private final double exposure;
    private final Map<String, String> attributes;
    private final int valueDate;
    private CreditLineTierStatus status;

    public CreditLineTier(
            String code,
            String label,
            double budget,
            boolean archived,
            int graceDays,
            int capacity,
            String glAccount,
            String notes,
            double exposure,
            Map<String, String> attributes,
            int valueDate,
            CreditLineTierStatus status) {
        this.code = code;
        this.label = label;
        this.budget = budget;
        this.archived = archived;
        this.graceDays = graceDays;
        this.capacity = capacity;
        this.glAccount = glAccount;
        this.notes = notes;
        this.exposure = exposure;
        this.attributes = attributes;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getBudget() {
        return budget;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public double getExposure() {
        return exposure;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getValueDate() {
        return valueDate;
    }

    public CreditLineTierStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineTierStatus status) {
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

    public boolean canMoveTo(CreditLineTierStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == CreditLineTierStatus.DONE || next == CreditLineTierStatus.FAILED;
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
                return next == CreditLineTierStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(CreditLineTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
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

    public double weightedLoad() {
        return Math.round((exposure - budget) * 100.0) / 100.0;
    }

    public CreditLineTier copy() {
        return new CreditLineTier(
                code,
                label,
                budget,
                archived,
                graceDays,
                capacity,
                glAccount,
                notes,
                exposure,
                attributes,
                valueDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
