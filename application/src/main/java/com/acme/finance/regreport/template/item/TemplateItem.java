package com.acme.finance.regreport.template.item;

import com.acme.finance.kit.text.Text;

/** One template item, with what the planners need to act on it. */
public final class TemplateItem {
    private String code;
    private String label;
    private final int valueDate;
    private int batchSize;
    private final String contactEmail;
    private TemplateItemStatus status;

    public TemplateItem(
            String code,
            String label,
            int valueDate,
            int batchSize,
            String contactEmail,
            TemplateItemStatus status) {
        this.code = code;
        this.label = label;
        this.valueDate = valueDate;
        this.batchSize = batchSize;
        this.contactEmail = contactEmail;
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

    public int getValueDate() {
        return valueDate;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public TemplateItemStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateItemStatus status) {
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

    public boolean canMoveTo(TemplateItemStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == TemplateItemStatus.PUBLISHED;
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

    public void moveTo(TemplateItemStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template item %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double netVolume() {
        return Math.round(((double) batchSize - (double) valueDate) * 100.0) / 100.0;
    }

    public TemplateItem copy() {
        return new TemplateItem(code, label, valueDate, batchSize, contactEmail, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
