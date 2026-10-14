package com.acme.finance.taxops.filing.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A filing record. Its code is unique within a tenant. */
public final class FilingRecord {
    private String code;
    private String label;
    private final int bookingDate;
    private final int batchSize;
    private final double minimum;
    private final String category;
    private double exposure;
    private final List<String> tags;
    private final double ceiling;
    private final double fxRate;
    private final double amount;
    private FilingRecordStatus status;

    public FilingRecord(
            String code,
            String label,
            int bookingDate,
            int batchSize,
            double minimum,
            String category,
            double exposure,
            List<String> tags,
            double ceiling,
            double fxRate,
            double amount,
            FilingRecordStatus status) {
        this.code = code;
        this.label = label;
        this.bookingDate = bookingDate;
        this.batchSize = batchSize;
        this.minimum = minimum;
        this.category = category;
        this.exposure = exposure;
        this.tags = tags;
        this.ceiling = ceiling;
        this.fxRate = fxRate;
        this.amount = amount;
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

    public int getBookingDate() {
        return bookingDate;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getCategory() {
        return category;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getAmount() {
        return amount;
    }

    public FilingRecordStatus getStatus() {
        return status;
    }

    public void setStatus(FilingRecordStatus status) {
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

    public boolean canMoveTo(FilingRecordStatus next) {
        switch (status) {
            case NEW -> {
                return next == FilingRecordStatus.FAILED;
            }
            case QUEUED -> {
                return next == FilingRecordStatus.RUNNING || next == FilingRecordStatus.FAILED;
            }
            case RUNNING -> {
                return next == FilingRecordStatus.FAILED;
            }
            case DONE -> {
                return next == FilingRecordStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(FilingRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "filing record", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netTotal() {
        return Math.round(((double) batchSize - fxRate) * 100.0) / 100.0;
    }

    public FilingRecord copy() {
        return new FilingRecord(
                code,
                label,
                bookingDate,
                batchSize,
                minimum,
                category,
                exposure,
                tags,
                ceiling,
                fxRate,
                amount,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
